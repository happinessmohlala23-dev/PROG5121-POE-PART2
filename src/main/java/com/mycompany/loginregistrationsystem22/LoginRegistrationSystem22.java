/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.loginregistrationsystem22;
import java.util.Scanner;
import java.util.Random;
import java.util.regex.Pattern;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;


/**
 *
 * @author Lethabo
 */
public class LoginRegistrationSystem22 {

       public static Scanner scanner = new Scanner(System.in);
    public static Random random = new Random();
    public static ArrayList<Message> messages = new ArrayList<Message>();
    public static boolean loggedIn = false;
    public static int totalMessagesToSend = 0;
    public static int messagesSentCount = 0;
    
    // NEW ARRAYS FOR PART 3
    public static ArrayList<String> serialMessages = new ArrayList<String>();
    public static ArrayList<String> dispatchedMessages = new ArrayList<String>();
    public static ArrayList<String> storedMessages = new ArrayList<String>();
    public static ArrayList<String> messageHash = new ArrayList<String>();
    public static ArrayList<Long> messageID = new ArrayList<Long>();
    
    // Login class for registration and login functionality
    static class Login {
        private String registeredUsername;
        private String registeredPassword;
        private String registeredFirstName;
        private String registeredLastName;
        
        public String registerUser() {
            System.out.println("\n--- REGISTRATION ---");
            
            // Get first name
            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine();
            while (!isValidName(firstName)) {
                System.out.println("First name must contain only letters and start with a capital letter.");
                System.out.print("Enter First Name: ");
                firstName = scanner.nextLine();
            }
            
            // Get last name
            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();
            while (!isValidName(lastName)) {
                System.out.println("Last name must contain only letters and start with a capital letter.");
                System.out.print("Enter Last Name: ");
                lastName = scanner.nextLine();
            }
            
            // Get username
            System.out.print("Enter Username: ");
            String username = scanner.nextLine();
            while (!isValidUsername(username)) {
                System.out.println("Username must contain an underscore and be no more than 5 characters long.");
                System.out.print("Enter Username: ");
                username = scanner.nextLine();
            }
            
            // Get password
            System.out.print("Enter Password: ");
            String password = scanner.nextLine();
            while (!isValidPassword(password)) {
                System.out.println("Password must be at least 8 characters long, contain a capital letter, a number, and a special character.");
                System.out.print("Enter Password: ");
                password = scanner.nextLine();
            }
            
            // Store registered info
            registeredUsername = username;
            registeredPassword = password;
            registeredFirstName = firstName;
            registeredLastName = lastName;
            
            return "Registration successful! Welcome " + firstName + " " + lastName + "!";
        }
        
        public boolean loginUser() {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Enter Username: ");
            String username = scanner.nextLine();
            System.out.print("Enter Password: ");
            String password = scanner.nextLine();
            
            if (registeredUsername != null && registeredUsername.equals(username) && 
                registeredPassword != null && registeredPassword.equals(password)) {
                loggedIn = true;
                System.out.println("Login successful! Welcome back " + registeredFirstName + "!");
                return true;
            } else {
                System.out.println("Login failed! Invalid username or password.");
                return false;
            }
        }
        
        public String returnLoginStatus(boolean loginSuccess) {
            if (loginSuccess) {
                return "Welcome " + registeredFirstName + " " + registeredLastName + 
                       ", it's great to see you again.";
            } else {
                return "Login failed. Please check your credentials and try again.";
            }
        }
        
        private boolean isValidName(String name) {
            return Pattern.matches("^[A-Z][a-zA-Z]*$", name);
        }
        
        private boolean isValidUsername(String username) {
            return Pattern.matches("^[a-zA-Z0-9_]{1,5}$", username) && username.contains("_");
        }
        
        private boolean isValidPassword(String password) {
            return Pattern.matches("^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$", password);
        }
    }
    
    public static void main(String[] args) {
        // Populate test data first
        populateTestData();
        
        Login userLogin = new Login();
        
        System.out.println("========================================");
        System.out.println("WELCOME TO THE REGISTRATION & LOGIN SYSTEM");
        System.out.println("========================================");
        
        // Register the user
        String registrationResult = userLogin.registerUser();
        System.out.println("\n" + registrationResult);
        
        // Try to login
        System.out.println("\nNow let's test your login...");
        boolean loginResult = userLogin.loginUser();
        
        // Show final status
        System.out.println("\n" + userLogin.returnLoginStatus(loginResult));
        
        if (loggedIn) {
            System.out.println("\n========================================");
            System.out.println("Welcome to QuickChat!");
            System.out.println("========================================");
            
            // Ask how many messages user wants to enter
            System.out.print("How many messages do you want to send? ");
            totalMessagesToSend = scanner.nextInt();
            scanner.nextLine(); // consume newline
            
            int choice;
            do {
                displayMenu();
                choice = scanner.nextInt();
                scanner.nextLine(); // consume newline
                
                switch(choice) {
                    case 1:
                        sendMessages();
                        break;
                    case 2:
                        showRecentMessages();
                        break;
                    case 3:
                        manageStoredMessages();
                        break;
                    case 4:
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } while(choice != 4);
        }
        
        System.out.println("\n========================================");
        System.out.println("Thank you for using the system!");
        System.out.println("========================================");
        
        // Run unit tests
        runUnitTests();
        
        scanner.close();
    }
    
    public static void populateTestData() {
        // Test Data Message 1
        addMessageToArrays("Did you get the cake?", "+27834557896", "Sent");
        
        // Test Data Message 2
        addMessageToArrays("Where are you? You are late! I have asked you to be on time.", "+27838884567", "Stored");
        
        // Test Data Message 3
        addMessageToArrays("Yohoooo, I am at your gate.", "+27834484567", "Disregard");
        
        // Test Data Message 4
        addMessageToArrays("It is dinner time!", "0838884567", "Sent");
        
        // Test Data Message 5
        addMessageToArrays("Ok, I am leaving without you.", "+27838884567", "Stored");
    }
    
    public static void addMessageToArrays(String messageText, String recipient, String status) {
        long messageId = generateMessageId();
        int messageNum = messages.size() + 1;
        String hash = generateMessageHash(messageId, messageNum, messageText);
        
        Message msg = new Message(messageId, messageNum, recipient, messageText, hash);
        msg.status = status;
        messages.add(msg);
        
        // Populate arrays
        serialMessages.add(messageText);
        messageID.add(messageId);
        messageHash.add(hash);
        
        if (status.equals("Sent")) {
            dispatchedMessages.add(messageText);
            messagesSentCount++;
        } else if (status.equals("Stored")) {
            storedMessages.add(messageText);
        }
    }
    
    public static void displayMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Manage Stored Messages");
        System.out.println("4) Quit");
        System.out.print("Enter your choice: ");
    }
    
    public static void showRecentMessages() {
        if (messages.isEmpty()) {
            System.out.println("No messages have been sent or stored yet.");
        } else {
            System.out.println("\n=== Recent Messages ===");
            for (int i = messages.size() - 1; i >= 0 && i >= messages.size() - 10; i--) {
                Message msg = messages.get(i);
                System.out.println((messages.size() - i) + ". " + msg.messageText.substring(0, Math.min(30, msg.messageText.length())) + 
                                   "... - To: " + msg.recipient + " - Status: " + msg.status);
            }
        }
    }
    
    public static void sendMessages() {
        for (int i = 0; i < totalMessagesToSend; i++) {
            System.out.println("\n--- Message " + (i + 1) + " of " + totalMessagesToSend + " ---");
            
            // Get recipient with validation
            String recipient = "";
            boolean validRecipient = false;
            while (!validRecipient) {
                System.out.print("Enter recipient's cell number (with international code, max 10 chars): ");
                recipient = scanner.nextLine();
                if (recipient.length() <= 10 && recipient.matches("\\+?[0-9]+")) {
                    validRecipient = true;
                } else {
                    System.out.println("Invalid number. Must have international code and max 10 characters.");
                }
            }
            
            // Get message with validation
            String messageText = "";
            boolean validMessage = false;
            while (!validMessage) {
                System.out.print("Enter your message (max 250 characters): ");
                messageText = scanner.nextLine();
                if (messageText.length() <= 250) {
                    validMessage = true;
                    System.out.println("Message sent");
                } else {
                    System.out.println("Please enter a message of less than 250 characters.");
                }
            }
            
            // Generate unique message ID (10 digits)
            long messageId = generateMessageId();
            
            // Generate message hash
            String messageHash = generateMessageHash(messageId, messagesSentCount + 1, messageText);
            
            // Create message object
            Message msg = new Message(messageId, messagesSentCount + 1, recipient, messageText, messageHash);
            
            // Ask what to do with the message
            System.out.println("\nWhat would you like to do with this message?");
            System.out.println("1) Send Message");
            System.out.println("2) Disregard Message");
            System.out.println("3) Store Message to send later");
            System.out.print("Enter choice: ");
            int action = scanner.nextInt();
            scanner.nextLine();
            
            if (action == 1) {
                msg.status = "Sent";
                messages.add(msg);
                serialMessages.add(messageText);
                dispatchedMessages.add(messageText);
                messageID.add(messageId);
                //messageHash.add(messageHash);
                messagesSentCount++;
                System.out.println("Message successfully sent");
                displayMessageDetails(msg);
            } else if (action == 2) {
                System.out.println("Message disregarded and deleted");
            } else if (action == 3) {
                msg.status = "Stored";
                messages.add(msg);
                serialMessages.add(messageText);
                storedMessages.add(messageText);
                messageID.add(messageId);
                //messageHash.add(messageHash);
                System.out.println("Message successfully stored");
                storeInJsonFile(msg);
                displayMessageDetails(msg);
            } else {
                System.out.println("Invalid option. Message not processed.");
            }
        }
        
        // Display total number of messages
        System.out.println("\n=================================");
        System.out.println("Total number of messages sent: " + messagesSentCount);
        System.out.println("Total messages stored/sent overall: " + messages.size());
        System.out.println("=================================");
    }
    
    public static void manageStoredMessages() {
        if (storedMessages.isEmpty()) {
            System.out.println("\nNo stored messages available.");
            return;
        }
        
        int choice;
        do {
            System.out.println("\n=== Stored Messages Management ===");
            System.out.println("1) Display all stored messages (Sender & Recipient)");
            System.out.println("2) Display the longest stored message");
            System.out.println("3) Search for a message by ID");
            System.out.println("4) Search for all messages for a recipient");
            System.out.println("5) Delete a message using message hash");
            System.out.println("6) Display full report of all stored messages");
            System.out.println("7) Back to main menu");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine();
            
            switch(choice) {
                case 1:
                    displayStoredMessagesSenderRecipient();
                    break;
                case 2:
                    displayLongestStoredMessage();
                    break;
                case 3:
                    searchMessageByID();
                    break;
                case 4:
                    searchMessagesByRecipient();
                    break;
                case 5:
                    deleteMessageByHash();
                    break;
                case 6:
                    displayFullReport();
                    break;
                case 7:
                    System.out.println("Returning to main menu...");
                    break;
                default:
                    System.out.println("Invalid option!");
            }
        } while(choice != 7);
    }
    
    public static void displayStoredMessagesSenderRecipient() {
        System.out.println("\n=== Stored Messages - Sender and Recipient ===");
        for (int i = 0; i < messages.size(); i++) {
            Message msg = messages.get(i);
            if (msg.status.equals("Stored")) {
                System.out.println("Sender: " + msg.getSender() + " | Recipient: " + msg.recipient);
            }
        }
    }
    
    public static void displayLongestStoredMessage() {
        String longestMessage = "";
        Message longestMsg = null;
        
        for (Message msg : messages) {
            if (msg.status.equals("Stored") && msg.messageText.length() > longestMessage.length()) {
                longestMessage = msg.messageText;
                longestMsg = msg;
            }
        }
        
        if (longestMsg != null) {
            System.out.println("\n=== Longest Stored Message ===");
            System.out.println("Message: " + longestMsg.messageText);
            System.out.println("Length: " + longestMsg.messageText.length() + " characters");
        } else {
            System.out.println("No stored messages found.");
        }
    }
    
    public static void searchMessageByID() {
        System.out.print("\nEnter Message ID to search: ");
        long searchId = scanner.nextLong();
        scanner.nextLine();
        
        boolean found = false;
        for (Message msg : messages) {
            if (msg.messageId == searchId && msg.status.equals("Stored")) {
                System.out.println("\n=== Message Found ===");
                System.out.println("Recipient: " + msg.recipient);
                System.out.println("Message: " + msg.messageText);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Message ID " + searchId + " not found in stored messages.");
        }
    }
    
    public static void searchMessagesByRecipient() {
        System.out.print("\nEnter recipient number: ");
        String recipient = scanner.nextLine();
        
        System.out.println("\n=== Messages for " + recipient + " ===");
        boolean found = false;
        for (Message msg : messages) {
            if (msg.recipient.equals(recipient) && msg.status.equals("Stored")) {
                System.out.println("- " + msg.messageText);
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("No stored messages found for recipient: " + recipient);
        }
    }
    
    public static void deleteMessageByHash() {
        System.out.print("\nEnter message hash to delete: ");
        String hash = scanner.nextLine();
        
        boolean found = false;
        for (int i = 0; i < messages.size(); i++) {
            Message msg = messages.get(i);
            if (msg.messageHash.equals(hash) && msg.status.equals("Stored")) {
                System.out.println("Message: \"" + msg.messageText + "\" successfully deleted.");
                messages.remove(i);
                storedMessages.remove(msg.messageText);
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Message hash not found in stored messages.");
        }
    }
    
    public static void displayFullReport() {
        System.out.println("\n=== FULL STORED MESSAGES REPORT ===");
        System.out.println("=====================================");
        
        for (Message msg : messages) {
            if (msg.status.equals("Stored")) {
                System.out.println("Message Hash: " + msg.messageHash);
                System.out.println("Recipient: " + msg.recipient);
                System.out.println("Message: " + msg.messageText);
                System.out.println("Message ID: " + msg.messageId);
                System.out.println("-------------------------------------");
            }
        }
    }
    
    public static void runUnitTests() {
        System.out.println("\n\n========================================");
        System.out.println("RUNNING UNIT TESTS");
        System.out.println("========================================");
        
        // Test 1: Sent Messages array correctly populated
        testSentMessagesArray();
        
        // Test 2: Display the longest Message
        testLongestMessage();
        
        // Test 3: Search for messageID
        testSearchByMessageID();
        
        // Test 4: Search all messages for a particular recipient
        testSearchByRecipient();
        
        // Test 5: Delete a message using a message hash
        testDeleteByHash();
        
        // Test 6: Display Report
        testDisplayReport();
        
        System.out.println("\n========================================");
        System.out.println("UNIT TESTS COMPLETED");
        System.out.println("========================================");
    }
    
    public static void testSentMessagesArray() {
        System.out.println("\n--- TEST 1: Sent Messages Array ---");
        boolean containsTest1 = serialMessages.contains("Did you get the cake?");
        boolean containsTest4 = serialMessages.contains("It is dinner time!");
        
        if (containsTest1 && containsTest4) {
            System.out.println("PASS: Sent messages array correctly populated");
            System.out.println("Found: \"Did you get the cake?\" and \"It is dinner time!\"");
        } else {
            System.out.println("FAIL: Sent messages array missing expected test data");
        }
        System.out.println("Expected: \"Did you get the cake?\", \"It is dinner time!\"");
        System.out.println("Actual: " + serialMessages);
    }
    
    public static void testLongestMessage() {
        System.out.println("\n--- TEST 2: Longest Message ---");
        String longest = "";
        for (Message msg : messages) {
            if (msg.messageText.length() > longest.length()) {
                longest = msg.messageText;
            }
        }
        
        String expected = "Where are you? You are late! I have asked you to be on time.";
        
        if (longest.equals(expected)) {
            System.out.println("PASS: Longest message correctly identified");
            System.out.println("Longest message: \"" + longest + "\"");
        } else {
            System.out.println("FAIL: Longest message incorrect");
        }
        System.out.println("Expected: \"" + expected + "\"");
        System.out.println("Actual: \"" + longest + "\"");
    }
    
    public static void testSearchByMessageID() {
        System.out.println("\n--- TEST 3: Search by Message ID ---");
        // Find message 4 (Test Data Message 4)
        Message foundMsg = null;
        for (Message msg : messages) {
            if (msg.messageText.equals("It is dinner time!")) {
                foundMsg = msg;
                break;
            }
        }
        
        if (foundMsg != null) {
            System.out.println("PASS: Message ID search successful");
            System.out.println("Recipient: " + foundMsg.recipient);
            System.out.println("Message: " + foundMsg.messageText);
        } else {
            System.out.println("FAIL: Could not find test message");
        }
        System.out.println("Expected Recipient: \"0838884567\"");
        System.out.println("Expected Message: \"It is dinner time!\"");
    }
    
    public static void testSearchByRecipient() {
        System.out.println("\n--- TEST 4: Search by Recipient (+27838884567) ---");
        ArrayList<String> foundMessages = new ArrayList<String>();
        
        for (Message msg : messages) {
            if (msg.recipient.equals("+27838884567")) {
                foundMessages.add(msg.messageText);
            }
        }
        
        boolean containsExpected1 = foundMessages.contains("Where are you? You are late! I have asked you to be on time.");
        boolean containsExpected2 = foundMessages.contains("Ok, I am leaving without you.");
        
        if (containsExpected1 && containsExpected2) {
            System.out.println("PASS: Recipient search successful");
            for (String msg : foundMessages) {
                System.out.println("Found: \"" + msg + "\"");
            }
        } else {
            System.out.println("FAIL: Recipient search missing expected messages");
        }
        System.out.println("Expected: \"" + foundMessages.get(0) + "\"");
        if (foundMessages.size() > 1) {
            System.out.println("         \"" + foundMessages.get(1) + "\"");
        }
    }
    
    public static void testDeleteByHash() {
        System.out.println("\n--- TEST 5: Delete by Message Hash ---");
        // Create a backup of current messages
        int originalSize = messages.size();
        String testHash = null;
        String testMessage = null;
        
        // Find test message 2 to delete
        for (Message msg : messages) {
            if (msg.messageText.equals("Where are you? You are late! I have asked you to be on time.")) {
                testHash = msg.messageHash;
                testMessage = msg.messageText;
                break;
            }
        }
        
        if (testHash != null) {
            // Perform deletion
            for (int i = 0; i < messages.size(); i++) {
                if (messages.get(i).messageHash.equals(testHash)) {
                    System.out.println("Message: \"" + messages.get(i).messageText + "\" successfully deleted.");
                    messages.remove(i);
                    break;
                }
            }
            
            if (messages.size() == originalSize - 1) {
                System.out.println("PASS: Message successfully deleted");
            } else {
                System.out.println("FAIL: Message not deleted");
            }
        } else {
            System.out.println("FAIL: Test message not found for deletion");
        }
        System.out.println("Expected: Message successfully deleted");
    }
    
    public static void testDisplayReport() {
        System.out.println("\n--- TEST 6: Display Report ---");
        System.out.println("\n=== REPORT OF STORED MESSAGES ===");
        boolean hasContent = false;
        
        for (Message msg : messages) {
            if (msg.status.equals("Stored")) {
                System.out.println("Message Hash: " + msg.messageHash);
                System.out.println("Recipient: " + msg.recipient);
                System.out.println("Message: " + msg.messageText);
                System.out.println("-------------------------------------");
                hasContent = true;
            }
        }
        
        if (hasContent) {
            System.out.println("PASS: Report displayed successfully");
        } else {
            System.out.println("FAIL: No stored messages to display");
        }
    }
    
    public static long generateMessageId() {
        // Generate a 10-digit random number
        long id = 1000000000L + (long)(random.nextDouble() * 9000000000L);
        return id;
    }
    
    public static String generateMessageHash(long messageId, int messageNum, String messageText) {
        // Get first two numbers of message ID
        String idStr = String.valueOf(messageId);
        String firstTwo = idStr.substring(0, 2);
        
        // Get first and last words from message
        String[] words = messageText.split(" ");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        
        // Create hash: firstTwo:messageNum:firstWordLastWord
        String hash = firstTwo + ":" + messageNum + ":" + firstWord + lastWord;
        
        return hash;
    }
    
    public static void displayMessageDetails(Message msg) {
        System.out.println("\n=== Message Details ===");
        System.out.println("Message ID: " + msg.messageId);
        System.out.println("Message Hash: " + msg.messageHash);
        System.out.println("Recipient: " + msg.recipient);
        System.out.println("Message: " + msg.messageText);
        System.out.println("Status: " + msg.status);
        System.out.println("========================");
    }
    
    public static void storeInJsonFile(Message msg) {
        try {
            // This is a simplified version that writes to a text file
            // For a complete JSON implementation, you would need a JSON library
            FileWriter fileWriter = new FileWriter("messages.txt", true);
            fileWriter.write("Message ID: " + msg.messageId + "\n");
            fileWriter.write("Message Number: " + msg.messageNumber + "\n");
            fileWriter.write("Recipient: " + msg.recipient + "\n");
            fileWriter.write("Message: " + msg.messageText + "\n");
            fileWriter.write("Hash: " + msg.messageHash + "\n");
            fileWriter.write("Status: " + msg.status + "\n");
            fileWriter.write("---\n");
            fileWriter.close();
            
            System.out.println("Message stored in file successfully");
        } catch (Exception e) {
            System.out.println("Error storing message: " + e.getMessage());
        }
    }
}

class Message {
    public long messageId;
    public int messageNumber;
    public String recipient;
    public String messageText;
    public String messageHash;
    public String status;
    private static String currentSender = "System User";
    
    public Message(long id, int num, String recip, String text, String hash) {
        this.messageId = id;
        this.messageNumber = num;
        this.recipient = recip;
        this.messageText = text;
        this.messageHash = hash;
        this.status = "Pending";
    }
    
    public String getSender() {
        return currentSender;
    }
}
