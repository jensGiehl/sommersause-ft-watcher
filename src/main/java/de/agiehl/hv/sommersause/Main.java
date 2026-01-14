package de.agiehl.hv.sommersause;

import org.apache.commons.cli.ParseException;

public class Main {
    public static void main(String[] args) {
        try {
            Config config = Config.parse(args);

            TelegramNotifier notifier = new TelegramNotifier(config.getTelegramBotToken(), config.getTelegramChatId());
            StateStore stateStore = new StateStore(config.getStateFile(), config.getContentFile());
            WebsiteChecker checker = new WebsiteChecker(config.getUrl(), notifier, stateStore);

            checker.check();
        } catch (ParseException e) {
            System.err.println("Error parsing arguments: " + e.getMessage());
            System.exit(1);
        }
    }
}
