package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes {
    public static void main(String[] args) {

        // Step 1: Create an array of 10 favorite quotes
        String[] favQuotes = {
                "“Do or do not. There is no try.” — Yoda (Star Wars)",
                "“The most effective way to do it is to do it.” — Amelia Earhart",
                "“Keep your face always toward the sunshine, and shadows will fall behind you.” — Helen Keller",
                "“You have brains in your head. You have feet in your shoes. You can steer yourself any direction you choose.” — Dr. Seuss",
                "“Believe you can and you're halfway there.” — Theodore Roosevelt",
                "“Success is not final, failure is not fatal: It is the courage to continue that counts.” — Winston Churchill",
                "“It always seems impossible until it's done.” — Nelson Mandela",
                "“Your time is limited, don't waste it living someone else's life.” — Steve Jobs",
                "“The only impossible journey is the one you never begin.” — Tony Robbins",
                "“What you get by achieving your goals is not as important as what you become by achieving your goals.” — Zig Ziglar"
        };

        Scanner quoteScanner = new Scanner(System.in);

        try {
            // Ger user input
            System.out.print("Select a number between 1 and 10: ");
            int choice = quoteScanner.nextInt();

            //See if the number is valid
            if (choice >= 1 && choice <= 10) {
                System.out.println("\nHere’s your quote:");
                System.out.println(favQuotes[choice - 1]);
            } else {
                System.out.println("Invalid number! Please run the program again and select between 1 and 10.");
            }

        } catch (Exception e) {
            // In case of string input
            System.out.println("Oops! That’s not a valid number. Please run the program again and enter a number between 1 and 10.");
        }
    }
}