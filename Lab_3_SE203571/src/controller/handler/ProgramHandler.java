package controller.handler;

import controller.manager.EmployeeManager;
import util.Inputter;
import view.View;

public class ProgramHandler {

    // ─────────────── Feature 1: Load data from file ───────────────
    public void loadData(EmployeeManager empManager, View view) {
        System.out.println("--- Load Employee Data from File ---");
        empManager.loadFromFile();
    }

    // ─────────────── Feature 8: Save data to file ───────────────
    public void saveData(EmployeeManager empManager, View view) {
        System.out.println("--- Save Employee Data to File ---");
        empManager.saveToFile();
    }

    // ─────────────── Feature 9: Quit program ───────────────
    public void quit(EmployeeManager empManager, Inputter input, View view) {
        if (empManager.isModified()) {
            String ans = input.getString("You have unsaved changes. Save before exiting? (Y/N): ");
            if (ans.equalsIgnoreCase("Y")) {
                saveData(empManager, view);
            }
        }
        System.out.println("Thank you for using the Employee Payroll Management System. Goodbye!");
        System.exit(0);
    }
}
