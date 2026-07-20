package model;

import util.EmployeesValid;

public class Employee {

    private String id;
    private String name;
    private Role role;
    private double baseSalary;
    private int workingDays;
    private double bonus;
    private boolean active;

    public Employee() {
    }

    public Employee(String id, String name, Role role, double baseSalary,
            int workingDays, double bonus, boolean active) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.baseSalary = baseSalary;
        this.workingDays = workingDays;
        this.bonus = bonus;
        this.active = active;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public int getWorkingDays() {
        return workingDays;
    }

    public void setWorkingDays(int workingDays) {
        this.workingDays = workingDays;
    }

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public boolean isActive() {
        return active;
    }

    public void setStatus(boolean active) {
        this.active = active;
    }

    public String getStatus() {
        return active ? EmployeesValid.ACTIVE_STATUS : EmployeesValid.INACTIVE_STATUS;
    }

    public double calculateTotalSalary() {
        return baseSalary * (workingDays / (EmployeesValid.MAX_WORKING_DAYS * 1.0)) + bonus;
    }

    @Override
    public String toString() {
        return String.format("%-6s | %-20s | %-10s | %9.2f | %4d | %8.2f | %s",
                id, name, role.getDisplayName(), baseSalary, workingDays, bonus, getStatus());
    }
}
