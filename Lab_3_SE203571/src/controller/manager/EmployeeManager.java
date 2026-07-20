package controller.manager;

import file.EmployeeFile;
import java.util.ArrayList;
import java.util.List;
import model.Employee;
import model.Role;
import util.EmployeesValid;

public class EmployeeManager {

    private List<Employee> employees = new ArrayList<>();
    private boolean isModified = false;

    public EmployeeManager() {
        loadFromFile();
    }

    public List<Employee> getEmployees() {
        return new ArrayList<>(employees);
    }

    public boolean isModified() {
        return isModified;
    }

    // ──────────── Feature 1: Load from file ───────────────
    public void loadFromFile() {
        EmployeeFile fileIO = new EmployeeFile();
        List<Employee> loaded = fileIO.readFromFile();
        if (loaded == null) {
            return;
        }
        employees.clear();
        employees.addAll(loaded);
        isModified = false;
    }

    // ───────────── Feature 2: Add employee ───────────────
    public boolean addEmployee(Employee emp) {
        if (emp == null) {
            return false;
        }
        if (searchById(emp.getId()) != null) {
            return false;
        }
        employees.add(emp);
        isModified = true;
        return true;
    }

    // ──────────── Feature 3: Update employee ───────────────
    public boolean updateEmployee(String id, Role newRole, double newSalary,
            int newDays, double newBonus, int newStatus) {

        Employee existing = searchById(id);
        if (existing == null) {
            return false;
        }

        boolean changed = false;

        if (newRole != null && newRole != existing.getRole()) {
            existing.setRole(newRole);
            changed = true;
        }
        if (newSalary > 0 && newSalary != existing.getBaseSalary()) {
            existing.setBaseSalary(newSalary);
            changed = true;
        }

        if (newDays >= EmployeesValid.MIN_WORKING_DAYS && newDays <= EmployeesValid.MAX_WORKING_DAYS
                && newDays != existing.getWorkingDays()) {
            existing.setWorkingDays(newDays);
            changed = true;
        }

        if (newBonus >= 0 && newBonus != existing.getBonus()) {
            existing.setBonus(newBonus);
            changed = true;
        }

        if (newStatus == 1 && existing.isActive() != true) {
            existing.setStatus(true);
            changed = true;
        } else if (newStatus == 2 && existing.isActive() != false) {
            existing.setStatus(false);
            changed = true;
        }

        if (changed) {
            isModified = true;
        }
        return changed;
    }

    // ──────────── Feature 4: Remove employee ───────────────
    public boolean deactivateEmployee(String id) {
        Employee e = searchById(id);
        if (e == null) {
            return false;
        }
        e.setStatus(false);
        isModified = true;
        return true;
    }

    // ─────────────── Feature 5: Search ───────────────
    public Employee searchById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        for (Employee e : employees) {
            if (e.getId().equalsIgnoreCase(id.trim())) {
                return e;
            }
        }
        return null;
    }

    public List<Employee> searchByName(String namePart) {
        List<Employee> result = new ArrayList<>();
        if (namePart == null || namePart.trim().isEmpty()) {
            return result;
        }
        for (Employee e : employees) {
            if (e.getName().toLowerCase().contains(namePart.toLowerCase().trim())) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Employee> searchByRole(Role role) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.getRole() == role) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Employee> searchByStatus(boolean active) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees) {
            if (e.isActive() == active) {
                result.add(e);
            }
        }
        return result;
    }

    // ────────── Feature 6: Calculate payroll ───────────────
    public List<Employee> getActiveEmployees() {
        return searchByStatus(true);
    }

    // ────────────── Feature 8: Save to file ──────────────
    public void saveToFile() {
        EmployeeFile fileIO = new EmployeeFile();
        boolean flag = fileIO.saveToFile(employees);
        if (flag) {
            isModified = false;
        }
    }
}
