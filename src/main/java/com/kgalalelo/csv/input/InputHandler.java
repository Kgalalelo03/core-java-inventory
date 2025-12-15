package com.kgalalelo.csv.input;

import java.util.Scanner;

public class InputHandler {
    private final Scanner scanner = new Scanner(System.in);

    public String getOption(String prompt) {
        while (true) {
            System.out.println(prompt  + ":");
            String input = scanner.nextLine().trim();
            if (input.equalsIgnoreCase("exit")) {
                return null;
            }

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Please enter a value or 'exit'.");

        }
    }
}

