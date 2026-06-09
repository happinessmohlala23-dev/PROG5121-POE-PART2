/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 *
 * @author Lethabo
 */
public class Message {

public long messageId;
    public int messageNumber;
    public String recipient;
    public String messageText;
    public String messageHash;
    public String status;
    private static String currentSender = "System User";
    
    // Constructor
    public Message(long id, int num, String recip, String text, String hash) {
        this.messageId = id;
        this.messageNumber = num;
        this.recipient = recip;
        this.messageText = text;
        this.messageHash = hash;
        this.status = "Pending";
    }
    
    // Getter methods
    public long getMessageId() {
        return messageId;
    }
    
    public int getMessageNumber() {
        return messageNumber;
    }
    
    public String getRecipient() {
        return recipient;
    }
    
    public String getMessageText() {
        return messageText;
    }
    
    public String getMessageHash() {
        return messageHash;
    }
    
    public String getStatus() {
        return status;
    }
    
    public String getSender() {
        return currentSender;
    }
    
    // Setter methods
    public void setStatus(String status) {
        this.status = status;
    }
    
    public void setRecipient(String recipient) {
        this.recipient = recipient;
    }
    
    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }
    
    public static void setCurrentSender(String sender) {
        currentSender = sender;
    }
    
    // Utility methods
    public int getMessageLength() {
        return messageText.length();
    }
    
    public boolean isSent() {
        return status.equals("Sent");
    }
    
    public boolean isStored() {
        return status.equals("Stored");
    }
    
    public boolean isDisregarded() {
        return status.equals("Disregard");
    }
    
    public boolean isPending() {
        return status.equals("Pending");
    }
    
    public String getShortMessage(int maxLength) {
        if (messageText.length() <= maxLength) {
            return messageText;
        }
        return messageText.substring(0, maxLength) + "...";
    }
    
    public boolean containsKeyword(String keyword) {
        return messageText.toLowerCase().contains(keyword.toLowerCase());
    }
    
    public String getFormattedDetails() {
        return String.format(
            "Message ID: %d\n" +
            "Message Number: %d\n" +
            "Sender: %s\n" +
            "Recipient: %s\n" +
            "Status: %s\n" +
            "Hash: %s\n" +
            "Message: %s\n" +
            "Length: %d characters",
            messageId, messageNumber, currentSender, recipient, 
            status, messageHash, messageText, getMessageLength()
        );
    }
    
    public String getSimpleDisplay() {
        return String.format("[%s] To: %s - %s", 
            status, recipient, getShortMessage(30));
    }
    
    @Override
    public String toString() {
        return getSimpleDisplay();
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Message message = (Message) obj;
        return messageId == message.messageId && 
               messageHash.equals(message.messageHash);
    }
    
    @Override
    public int hashCode() {
        return Long.hashCode(messageId) * 31 + messageHash.hashCode();
    }
}

    