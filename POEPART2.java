import java.util.*;

public class Message {
    private String messageID;
    private String recipient;
    private String message;
    private String messageHash;
    private static int totalMessages = 0;
    private static List<Message> sentMessages = new ArrayList<>();

    // Constructor
    public Message(String recipient, String message) {
        this.messageID = generateMessageID();
        this.recipient = recipient;
        this.message = message;
        this.messageHash = createMessageHash();
    }

    // Generate random 10-digit ID
    private String generateMessageID() {
        Random rand = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(rand.nextInt(10));
        }
        return sb.toString();
    }

    // Validate ID length
    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    // Validate recipient cell number
    public String checkRecipientCell() {
        if (recipient.length() <= 10 && recipient.startsWith("+")) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain an international code.";
        }
    }

    // Create message hash
    public String createMessageHash() {
        String[] words = message.split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        return messageID.substring(0, 2) + ":" + totalMessages + ";" + firstWord + lastWord;
    }

    // Send, store, or discard
    public String sendMessage(String option) {
        switch (option.toLowerCase()) {
            case "send":
                sentMessages.add(this);
                totalMessages++;
                return "Message successfully sent.";
            case "store":
                return "Message successfully stored.";
            case "discard":
                return "Press 0 to delete the message.";
            default:
                return "Invalid option.";
        }
    }

    // Print all messages
    public static void printMessages() {
        for (Message msg : sentMessages) {
            System.out.println("Message ID: " + msg.messageID);
            System.out.println("Message Hash: " + msg.messageHash);
            System.out.println("Recipient: " + msg.recipient);
            System.out.println("Message: " + msg.message);
            System.out.println("-----------------------------");
        }
    }

    // Return total messages
    public static int returnTotalMessages() {
        return totalMessages;
    }
}