package util;

import java.util.Scanner;

public class Inputter {

    private final Scanner sc;

    public Inputter() {
        this.sc = new Scanner(System.in);
    }

    public String getString(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    public int getMenuChoice(String prompt) {
        while (true) {
            String tmp = getString(prompt);
            try {
                return Integer.parseInt(tmp);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

    public String inputAndLoop(String prompt, String pattern) {
        while (true) {
            String tmp = getString(prompt);
            if (tmp.matches(pattern)) {
                return tmp;
            }
            System.out.println("Invalid input! Please try again.");
        }
    }

    public String inputNonEmpty(String prompt) {
        while (true) {
            String tmp = getString(prompt);
            if (!tmp.isEmpty()) {
                return tmp;
            }
            System.out.println("This field cannot be empty! Please try again.");
        }
    }

    public String inputUpdateNonEmpty(String fieldName) {
        String tmp = getString("  " + fieldName + " (Enter to keep old value): ");
        if (tmp.isEmpty()) {
            return "";
        }
        return tmp;
    }
}
