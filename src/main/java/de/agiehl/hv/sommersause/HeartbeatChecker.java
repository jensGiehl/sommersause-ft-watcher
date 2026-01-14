package de.agiehl.hv.sommersause;

import java.time.LocalDate;
import java.time.LocalTime;

public class HeartbeatChecker {
    private final TelegramNotifier notifier;
    private final StateStore stateStore;
    private static final LocalTime TARGET_TIME = LocalTime.of(10, 0);

    public HeartbeatChecker(TelegramNotifier notifier, StateStore stateStore) {
        this.notifier = notifier;
        this.stateStore = stateStore;
    }

    public void check() {
        LocalDate today = LocalDate.now();
        LocalDate lastHeartbeat = stateStore.getLastHeartbeatDate();

        if (lastHeartbeat != null && lastHeartbeat.equals(today)) {
            return;
        }

        if (LocalTime.now().isAfter(TARGET_TIME)) {
            notifier.sendMessage("Sommersause Watcher ist aktiv.");
            stateStore.saveHeartbeatDate(today);
        }
    }
}
