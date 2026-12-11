package ui;

import util.ExpiryDateParser;

import java.util.Scanner;

public class InputReader {
    private final Scanner scanner;

    public InputReader(Scanner scanner) {
        this.scanner = scanner;
    }

    public String readText(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty() && !value.contains("|")) return value;
            System.out.println("Please enter text without the | symbol.");
        }
    }

    public int readInt(String prompt, int minimum, int maximum) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(scanner.nextLine().trim());
                if (value >= minimum && value <= maximum) return value;
            } catch (NumberFormatException ignored) {
                
            }
            System.out.println("Enter a whole number from " + minimum + " to " + maximum + ".");
        }
    }

    public double readPrice() {
        while (true) {
            System.out.print("Price (BDT): ");
            try {
                double value = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(value) && value >= 0) return value;
            } catch (NumberFormatException ignored) {
                
            }
            System.out.println("Enter a price of zero or more.");
        }
    }

    public String readExpiry() {
        while (true) {
            String value = readText("Expiry (MM/YYYY or DD/MM/YYYY): ");
            if (ExpiryDateParser.parse(value) != null) return value;
            System.out.println("Use a date like 08/2027 or 15/08/2027.");
        }
    }

    public boolean readYesNo(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (value.equalsIgnoreCase("y")) return true;
            if (value.equalsIgnoreCase("n")) return false;
            System.out.println("Type y for yes or n for no.");
        }
    }

    public void waitForEnter() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
