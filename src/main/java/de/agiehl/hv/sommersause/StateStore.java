package de.agiehl.hv.sommersause;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StateStore {
    private final Path statePath;
    private final Path contentPath;

    public StateStore(String stateFile, String contentFile) {
        this.statePath = Paths.get(stateFile);
        this.contentPath = Paths.get(contentFile);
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
}
