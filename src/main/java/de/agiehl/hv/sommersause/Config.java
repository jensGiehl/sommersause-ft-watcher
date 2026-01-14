package de.agiehl.hv.sommersause;

import org.apache.commons.cli.*;

public class Config {
    private String telegramBotToken;
    private String telegramChatId;
    private String url = "https://www.unser-ferienprogramm.de/frankenthal/programm.php?x=alle";
    private String stateFile = "sommersause_state.txt";
    private String contentFile = "sommersause_content.txt";
    private String heartbeatFile = "sommersause_heartbeat.txt";

    public static Config parse(String[] args) throws ParseException {
        Options options = new Options();

        options.addOption(Option.builder("t")
                .longOpt("token")
                .hasArg()
                .desc("Telegram Bot Token")
                .required()
                .build());

        options.addOption(Option.builder("c")
                .longOpt("chat-id")
                .hasArg()
                .desc("Telegram Chat ID")
                .required()
                .build());

        options.addOption(Option.builder("u")
                .longOpt("url")
                .hasArg()
                .desc("URL to monitor")
                .build());

        options.addOption(Option.builder("s")
                .longOpt("state-file")
                .hasArg()
                .desc("File to store error state")
                .build());

        options.addOption(Option.builder("f")
                .longOpt("content-file")
                .hasArg()
                .desc("File to store last content")
                .build());

        options.addOption(Option.builder("h")
                .longOpt("heartbeat-file")
                .hasArg()
                .desc("File to store last heartbeat date")
                .build());

        CommandLineParser parser = new DefaultParser();
        CommandLine cmd = parser.parse(options, args);

        Config config = new Config();
        config.telegramBotToken = cmd.getOptionValue("token");
        config.telegramChatId = cmd.getOptionValue("chat-id");

        if (cmd.hasOption("url")) {
            config.url = cmd.getOptionValue("url");
        }
        if (cmd.hasOption("state-file")) {
            config.stateFile = cmd.getOptionValue("state-file");
        }
        if (cmd.hasOption("content-file")) {
            config.contentFile = cmd.getOptionValue("content-file");
        }
        if (cmd.hasOption("heartbeat-file")) {
            config.heartbeatFile = cmd.getOptionValue("heartbeat-file");
        }

        return config;
    }

    public String getTelegramBotToken() {
        return telegramBotToken;
    }

    public String getTelegramChatId() {
        return telegramChatId;
    }

    public String getUrl() {
        return url;
    }

    public String getStateFile() {
        return stateFile;
    }

    public String getContentFile() {
        return contentFile;
    }

    public String getHeartbeatFile() {
        return heartbeatFile;
    }
}
