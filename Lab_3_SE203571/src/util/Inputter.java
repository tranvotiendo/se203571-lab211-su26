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

    public int getIntInRange(String prompt, int min, int max) {
        while (true) {
            String tmp = getString(prompt);

            try {
                int choice = Integer.parseInt(tmp);

                if (choice < min || choice > max) {
                    System.out.println("Please enter a number between " + min + " and " + max + "!");
                    continue;
                }

                return choice;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer!");
            }
        }
    }

}
