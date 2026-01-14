# Sommersause Website Watcher

This application monitors the website [unser-ferienprogramm.de/frankenthal](https://www.unser-ferienprogramm.de/frankenthal/programm.php?x=alle) for changes. It specifically checks the content within the `div` with the class `card-body`. If a change is detected compared to the previous run, a notification is sent via Telegram.

It also tracks connection errors. If the website cannot be reached 20 times in a row, an error notification is sent.

Additionally, it sends a daily heartbeat message around 10:00 AM to confirm it's still active.

## Prerequisites

*   Java 23
*   Maven

## Configuration

The application is configured using command-line arguments.

### Required Arguments

*   `-t` or `--token`: The token of your Telegram Bot.
*   `-c` or `--chat-id`: The ID of the chat where notifications should be sent.

### Optional Arguments

*   `-u` or `--url`: The URL to monitor (default: `https://www.unser-ferienprogramm.de/frankenthal/programm.php?x=alle`).
*   `-s` or `--state-file`: File path to store the error state (default: `sommersause_state.txt`).
*   `-f` or `--content-file`: File path to store the last content (default: `sommersause_content.txt`).
*   `-h` or `--heartbeat-file`: File path to store the last heartbeat date (default: `sommersause_heartbeat.txt`).

## Telegram Bot Setup

1.  **Create a Bot:**
    *   Open Telegram and search for **@BotFather**.
    *   Send the command `/newbot`.
    *   Follow the instructions to name your bot.
    *   BotFather will provide you with an **API Token**. This is your `TELEGRAM_BOT_TOKEN`.

2.  **Get Chat ID:**
    *   Start a chat with your new bot (click "Start").
    *   Send a dummy message to the bot.
    *   Visit `https://api.telegram.org/bot<YOUR_BOT_TOKEN>/getUpdates` in your browser (replace `<YOUR_BOT_TOKEN>` with the actual token).
    *   Look for the `"chat"` object in the JSON response. The `"id"` field inside it is your `TELEGRAM_CHAT_ID`.

## How to Run

1.  Build the project using Maven:
    ```bash
    mvn clean package
    ```

2.  Run the application:
    ```bash
    java -jar target/sommersause-ft-1.0-SNAPSHOT.jar \
        --token "your_token_here" \
        --chat-id "your_chat_id_here"
    ```

    With optional arguments:
    ```bash
    java -jar target/sommersause-ft-1.0-SNAPSHOT.jar \
        --token "your_token_here" \
        --chat-id "your_chat_id_here" \
        --content-file "/path/to/content.txt"
    ```

## How it Works

*   **First Run:** The program fetches the website content, saves it to the content file, and exits. No notification is sent.
*   **Subsequent Runs:** The program fetches the content and compares it with the saved content.
    *   **Change Detected:** A Telegram message is sent with the link, and the new content is saved.
    *   **No Change:** Nothing happens.
*   **Error Handling:** If the website is unreachable, an error counter in the state file is incremented. If it reaches 20, a Telegram alert is sent, and the counter is reset.
*   **Heartbeat:** Once a day, after 10:00 AM, a "Sommersause Watcher ist aktiv" message is sent. The date of the last heartbeat is stored in `sommersause_heartbeat.txt`.
