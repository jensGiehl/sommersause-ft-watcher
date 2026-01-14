package de.agiehl.hv.sommersause;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class StateStore {
    private final Path statePath;
    private final Path contentPath;
    private final Path heartbeatPath;

    public StateStore(String stateFile, String contentFile, String heartbeatFile) {
        this.statePath = Paths.get(stateFile);
        this.contentPath = Paths.get(contentFile);
        this.heartbeatPath = Paths.get(heartbeatFile);
    }

    public int getErrorCount() {
        if (!Files.exists(statePath)) {
            return 0;
        }
        try {
            String content = Files.readString(statePath);
            return Integer.parseInt(content.trim());
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    public void saveErrorCount(int count) {
        try {
            Files.writeString(statePath, String.valueOf(count));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getLastContent() {
        if (!Files.exists(contentPath)) {
            return "";
        }
        try {
            return Files.readString(contentPath);
        } catch (IOException e) {
            return "";
        }
    }

    public void saveContent(String content) {
        try {
            Files.writeString(contentPath, content);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public LocalDate getLastHeartbeatDate() {
        if (!Files.exists(heartbeatPath)) {
            return null;
        }
        try {
            String content = Files.readString(heartbeatPath).trim();
            return LocalDate.parse(content);
        } catch (IOException | DateTimeParseException e) {
            return null;
        }
    }

    public void saveHeartbeatDate(LocalDate date) {
        try {
            Files.writeString(heartbeatPath, date.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
