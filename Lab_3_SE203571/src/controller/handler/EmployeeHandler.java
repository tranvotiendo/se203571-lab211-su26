package controller.handler;

import controller.manager.EmployeeManager;
import java.util.List;
import model.Employee;
import model.Role;
import util.EmployeesInputter;
import util.EmployeesValid;
import util.Inputter;
import view.View;

public class EmployeeHandler {

    // ─────────────── Feature 2: Add a new employee ───────────────
    public void addEmployee(EmployeeManager empManager, EmployeesInputter empInput,
            Inputter input, View view) {
        System.out.println("--- Add a New Employee ---");

        String id = empInput.inputEmployeeId("Employee ID: ");
        if (empManager.searchById(id) != null) {
            view.showError("This employee ID already exists!");
            return;
        }

        String name = empInput.inputNameNonEmpty("Full Name: ");

        view.showRoleChoice();
        Role role = empInput.inputRole();

        double baseSalary = empInput.inputBaseSalary();
        int workingDays = empInput.inputWorkingDays();
        double bonus = empInput.inputBonus();

        Employee emp = new Employee(id, name, role, baseSalary, workingDays, bonus, true);
        if (empManager.addEmployee(emp)) {
            view.showSuccess("Employee added successfully!");
        } else {
            view.showError("Failed to add employee!");
        }
    }

    // ─────────────── Feature 3: Update employee information ───────────────
    public void updateEmployee(EmployeeManager empManager, EmployeesInputter empInput,
            Inputter input, View view) {
        System.out.println("--- Update Employee ---");

        String id = empInput.inputEmployeeId("Enter Employee ID to update: ");
        Employee existing = empManager.searchById(id);
        if (existing == null) {
            view.showError("This employee does not exist!");
            return;
        }
        view.showEmployeeInfo(existing);
        System.out.println("(Press Enter to keep current value for each field)");

        view.showRoleChoice();
        Role newRole = empInput.inputUpdateRole();
        double newSalary = empInput.inputUpdateBaseSalary();
        int newDays = empInput.inputUpdateWorkingDays();
        double newBonus = empInput.inputUpdateBonus();
        int newStatus = empInput.inputUpdateStatus();

        boolean changed = empManager.updateEmployee(id, newRole, newSalary,
                newDays, newBonus, newStatus);

        if (changed) {
            view.showSuccess("Employee updated successfully!");
            view.showEmployeeInfo(empManager.searchById(id));
        } else {
            System.out.println("No changes made.");
        }
    }

    // ─────────────── Feature 4: Remove an employee by ID ───────────────
    public void removeEmployee(EmployeeManager empManager, EmployeesInputter empInput, Inputter input, View view) {
        System.out.println("--- Deactivate Employee ---");
        String id = empInput.inputEmployeeId("Enter Employee ID to deactivate: ");
        Employee emp = empManager.searchById(id);
        if (emp == null) {
            view.showError("This employee does not exist!");
            return;
        }
        if (emp.getStatus().equalsIgnoreCase(EmployeesValid.INACTIVE_STATUS)) {
            view.showError("This employee is already inactive!");
            return;
        }
        view.showEmployeeInfo(emp);
        String confirm = input.getString("Confirm deactivate? (Y/N): ");
        if (confirm.equalsIgnoreCase("Y")) {
            if (empManager.deactivateEmployee(id)) {
                view.showSuccess("Employee deactivated successfully!");
            }
        } else {
            System.out.println("Operation cancelled.");
        }
    }

    // ─────────────── Feature 5: Search employees by attribute ───────────────
    public void searchEmployee(EmployeeManager empManager, EmployeesInputter empInput,
            Inputter input, View view) {
        System.out.println("--- Search Employee ---");
        view.showSearchMenu();
        int choice = input.getIntInRange("Search by: ", 1, 4);

        List<Employee> result;
        switch (choice) {
            case 1:
                String id = empInput.inputEmployeeId("Enter Employee ID: ");
                Employee found = empManager.searchById(id);
                if (found == null) {
                    view.showError("No employee found with ID: " + id);
                } else {
                    view.showEmployeeInfo(found);
                }
                return;
            case 2:
                String namePart = empInput.inputNameNonEmpty("Enter name (partial): ");
                result = empManager.searchByName(namePart);
                break;
            case 3:
                view.showRoleChoice();
                Role role = empInput.inputRole();
                result = empManager.searchByRole(role);
                break;
            case 4:
                boolean status = empInput.inputStatus();
                result = empManager.searchByStatus(status);
                break;
            default:
                view.showError("Invalid search option!");
                return;
        }

        if (result.isEmpty()) {
            System.out.println("No employees found matching the criteria.");
        } else {
            view.showAllEmployees(result);
        }
    }

    // ─────────────── Feature 6: Calculate monthly payroll ───────────────
    public void calculatePayroll(EmployeeManager empManager, View view) {
        System.out.println("--- Monthly Payroll Report (Active Employees) ---");
        List<Employee> active = empManager.getActiveEmployees();
        if (active.isEmpty()) {
            System.out.println("No active employees found.");
            return;
        }
        view.showPayrollReport(active);
    }

    // ─────────────── Feature 7: Display employee list ───────────────
    public void displayEmployees(EmployeeManager empManager, View view) {
        System.out.println("--- Employee List ---");
        view.showAllEmployees(empManager.getEmployees());
    }
}
