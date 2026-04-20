package com.pluralsight;

import java.util.Scanner;

public class FamousQuotes
{
    static void main()
    {
        String[] quotes = {"\"Life is 10% of what happens to you and 90% of how you react to it.\" — Charles R. Swindoll",
                "\"The only way to do great work is to love what you do.\" — Steve Jobs",
                "\"Be the change that you wish to see in the world.\" — Mahatma Gandhi",
                "\"The best way to predict the future is to create it.\" — Abraham Lincoln",
                "\"You miss 100% of the shots you don't take.\" — Wayne Gretzky",
                "\"The best time to plant a tree was 20 years ago. The second best time is now.\" — Chinese Proverb",
                "\"It’s rarely a smooth journey. The road to success is always under construction.\" — Lily Tomlin",
                "\"Believe you can, and you're halfway there.\" — Theodore Roosevelt",
                "\"Self-doubt kills talent.\" Edie McClurg",
                "\"Your life only gets better when you get better.\" - Brian Tracy."};

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number from 1-10 to receive a quote: ");
        int choice = scanner.nextInt();

        if ((choice >= 1) && choice <= 10) {
            System.out.println(quotes[choice]);
        } else {
            System.out.println("Invalid choice");
        }
    }
}
