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
                        System.out.println("Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid option. Please try again.");
                }
            } while(choice != 3);
        }
        
        System.out.println("\n========================================");
        System.out.println("Thank you for using the system!");
        System.out.println("========================================");
        
        scanner.close();
    }
    
    public static void displayMenu() {
        System.out.println("\n=== Menu ===");
        System.out.println("1) Send Messages");
        System.out.println("2) Show recently sent messages");
        System.out.println("3) Quit");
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
                messagesSentCount++;
                System.out.println("Message successfully sent");
                displayMessageDetails(msg);
            } else if (action == 2) {
                System.out.println("Message disregarded and deleted");
            } else if (action == 3) {
                msg.status = "Stored";
                messages.add(msg);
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
    
    public Message(long id, int num, String recip, String text, String hash) {
        this.messageId = id;
        this.messageNumber = num;
        this.recipient = recip;
        this.messageText = text;
        this.messageHash = hash;
        this.status = "Pending";
    }
}