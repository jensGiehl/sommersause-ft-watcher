package de.agiehl.hv.sommersause;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.io.IOException;

public class WebsiteChecker {
    private final String url;
    private final TelegramNotifier notifier;
    private final StateStore stateStore;

    public WebsiteChecker(String url, TelegramNotifier notifier, StateStore stateStore) {
        this.url = url;
        this.notifier = notifier;
        this.stateStore = stateStore;
    }

    public void check() {
        try {
            Document doc = Jsoup.connect(url).get();
            Element cardBody = doc.selectFirst("div.card-body");
            
            if (cardBody == null) {
                handleError();
                return;
            }

            String currentContent = cardBody.html();
            String lastContent = stateStore.getLastContent();

            if (!lastContent.isEmpty() && !currentContent.equals(lastContent)) {
                notifier.sendMessage("Änderung erkannt: " + url);
            }

            stateStore.saveContent(currentContent);
            stateStore.saveErrorCount(0);

        } catch (IOException e) {
            handleError();
        }
    }

    private void handleError() {
        int errorCount = stateStore.getErrorCount() + 1;
        stateStore.saveErrorCount(errorCount);

        if (errorCount >= 20) {
            notifier.sendMessage("Fehler beim Abrufen der Webseite (20 Versuche fehlgeschlagen).");
            stateStore.saveErrorCount(0);
        }
    }
}
