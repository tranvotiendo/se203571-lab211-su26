package view;

import java.util.List;
import model.Employee;

public class View {

    private static final String MENU_DIVIDER
            = "========================================";
    private static final String LIST_DIVIDER
            = "-----------------------------------------------------------------------------------------";
    private static final String EMP_HEADER
            = String.format("%-6s | %-20s | %-10s | %9s | %4s | %8s | %s",
                    "ID", "Name", "Role", "BaseSalary", "Days", "Bonus", "Status");
    private static final String SHOW_INFO_DIVIDER
            = "-----------------------------------------------------\n";

    // ─────────────── Menu ───────────────
    public void showMenu() {
        System.out.println("\n" + MENU_DIVIDER);
        System.out.println("   Employee Payroll Management System");
        System.out.println(MENU_DIVIDER);
        System.out.println("  1. Load employee data from file");
        System.out.println("  2. Add a new employee");
        System.out.println("  3. Update employee information");
        System.out.println("  4. Remove an employee by ID");
        System.out.println("  5. Search employees by attribute");
        System.out.println("  6. Calculate monthly payroll");
        System.out.println("  7. Display employee list");
        System.out.println("  8. Save data to file");
        System.out.println("  9. Quit program");
        System.out.println(MENU_DIVIDER);
        System.out.print("Your choice: ");
    }

    public void showRoleChoice() {
        System.out.println("  1. Developer");
        System.out.println("  2. Tester");
        System.out.println("  3. Manager");
        System.out.println("  4. HR");
    }

    public void showSearchMenu() {
        System.out.println("  1. Search by ID");
        System.out.println("  2. Search by Name");
        System.out.println("  3. Search by Role");
        System.out.println("  4. Search by Status");
    }

    // ─────────────── Employee list ───────────────
    public void showAllEmployees(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            System.out.println("No employees found.");
            return;
        }
        System.out.println("\n" + LIST_DIVIDER);
        System.out.println(EMP_HEADER);
        System.out.println(LIST_DIVIDER);
        for (Employee e : employees) {
            System.out.println(e);
        }
        System.out.println(LIST_DIVIDER);
        System.out.println("Total: " + employees.size() + " employee(s).");
    }

    // ─────────────── Single employee detail ───────────────
    public void showEmployeeInfo(Employee e) {
        System.out.printf(
                SHOW_INFO_DIVIDER
                + "Employee ID  : %s\n"
                + "Name         : %s\n"
                + "Role         : %s\n"
                + "Base Salary  : %.2f\n"
                + "Working Days : %d\n"
                + "Bonus        : %.2f\n"
                + "Status       : %s\n"
                + SHOW_INFO_DIVIDER,
                e.getId(), e.getName(), e.getRole().getDisplayName(),
                e.getBaseSalary(), e.getWorkingDays(), e.getBonus(), e.getStatus());
    }

    // ─────────────── Payroll report ───────────────
    public void showPayrollReport(List<Employee> activeEmployees) {
        String payrollHeader = String.format("%-6s | %-20s | %-10s | %9s | %4s | %8s | %12s",
                "ID", "Name", "Role", "BaseSalary", "Days", "Bonus", "Total Salary");
        String payrollDivider
                = "---------------------------------------------------------------------------------------------------";

        System.out.println("\n" + payrollDivider);
        System.out.println(payrollHeader);
        System.out.println(payrollDivider);

        for (Employee e : activeEmployees) {
            double total = e.calculateTotalSalary();
            System.out.printf("%-6s | %-20s | %-10s | %9.2f | %4d | %8.2f | %12.2f%n",
                    e.getId(), e.getName(), e.getRole().getDisplayName(),
                    e.getBaseSalary(), e.getWorkingDays(), e.getBonus(), total);
        }

        System.out.println(payrollDivider);
    }

    // ─────────────── Messages ───────────────
    public void showSuccess(String msg) {
        System.out.println("[SUCCESS] " + msg);
    }

    public void showError(String msg) {
        System.out.println("[ERROR] " + msg);
    }
}
