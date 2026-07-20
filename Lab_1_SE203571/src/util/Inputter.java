package util;

import java.util.Scanner;

public class Inputter {

    private final Scanner sc;

    public Inputter() {
        this.sc = new Scanner(System.in);
    }

    public String getString(String mess) {
        System.out.print(mess);
        return sc.nextLine().trim();
    }

    public int getInt(String mess) {
        while (true) {
            String tmp = getString(mess);
            if (Acceptable.isValid(tmp, Acceptable.INTEGER_VALID)) {
                return Integer.parseInt(tmp);
            }
            System.out.print("Please enter a valid integer!: ");
        }
    }

    public double getFeeForUpdate(String mess, double oldFee) {
        while (true) {
            String tmp = getString(mess);
            if (tmp.isEmpty()) {
                return oldFee;
            }
            if (Acceptable.isValid(tmp, Acceptable.DOUBLE_VALID)) {
                return Double.parseDouble(tmp);
            }
            System.out.print("Please enter a valid double number!: ");
        }
    }

    public double getFee(String mess, String phone) {
        while (true) {
            String tmp = getString(mess).trim();
            double fee;
            if (tmp.isEmpty()) {
                fee = Acceptable.FEE_DEFAULT;
            } else if (Acceptable.isValid(tmp, Acceptable.DOUBLE_VALID)) {
                fee = Double.parseDouble(tmp);
            } else {
                System.out.print("Please enter a valid double number!: ");
                continue;
            }
            if (Acceptable.isValid(phone, Acceptable.VIETTEL_VALID)
               || Acceptable.isValid(phone, Acceptable.VNPT_VALID)) {
                fee *= 0.65;
            }
            return fee;
        }
    }

    public String inputAndLoop(String mess, String pattern) {
        while (true) {
            String tmp = getString(mess);
            if (Acceptable.isValid(tmp, pattern)) {
                return tmp;
            }
            System.out.println("Data is invalid! Re-enter ...");
        }
    }

    public String inputUpdate(String fieldName, String pattern) {
        while (true) {
            System.out.print(fieldName + " (Enter to keep old value): ");
            String tmp = getString("");

            if (tmp.isEmpty()) {
                return "";
            }
            if (Acceptable.isValid(tmp, pattern)) {
                return tmp;
            }

            System.out.println("Invalid " + fieldName + "! Re-enter...");
        }
    }

}
