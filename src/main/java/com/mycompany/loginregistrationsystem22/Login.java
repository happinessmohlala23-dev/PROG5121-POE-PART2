/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.loginregistrationsystem22;
import java.util.Scanner;
/**
 *
 * @author Lethabo
 */
public class Login {
  
    public String username;
    public String password;
    public boolean isRegistered;
    
    // Constructor
    public Login() {
        this.isRegistered = false;
    }
    
    // Method to register a new user
    public String registerUser() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("\n--- REGISTRATION ---");
        System.out.print("Enter desired username: ");
        this.username = scanner.nextLine();
        
        System.out.print("Enter desired password: ");
        this.password = scanner.nextLine();
        
        System.out.print("Confirm password: ");
        String confirmPassword = scanner.nextLine();
        
        // Validate password confirmation
        if (this.password.equals(confirmPassword)) {
            this.isRegistered = true;
            return "✅ Registration successful! Welcome, " + this.username + "!";
        } else {
            this.isRegistered = false;
            return "❌ Registration failed! Passwords do not match.";
        }
    }
    
    // Method to login an existing user
    public boolean loginUser() {
        if (!isRegistered) {
            System.out.println("⚠️ Please register first before logging in.");
            return false;
        }
        
        Scanner scanner = new Scanner(System.in);
        int attempts = 3;
        
        System.out.println("\n--- LOGIN ---");
        
        while (attempts > 0) {
            System.out.print("Username: ");
            String enteredUsername = scanner.nextLine();
            
            System.out.print("Password: ");
            String enteredPassword = scanner.nextLine();
            
            if (enteredUsername.equals(this.username) && enteredPassword.equals(this.password)) {
                System.out.println("✅ Login successful!");
                return true;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("❌ Invalid credentials! " + attempts + " attempts remaining.");
                } else {
                    System.out.println("❌ Too many failed attempts. Login locked.");
                }
            }
        }
        
        return false;
    }
    
    // Method to return login status message
    public String returnLoginStatus(boolean loginResult) {
        if (loginResult) {
            return "FINAL STATUS: You are now logged in as '" + username + "'.";
        } else {
            return "FINAL STATUS: Login failed. Please contact support or try again later.";
        }
    }
    
    // Getter methods (optional)
    public String getUsername() {
        return username;
    }
    
    public boolean isRegistered() {
        return isRegistered;
    }
}
