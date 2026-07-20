package file;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import model.Employee;
import model.Role;
import util.EmployeesValid;

public class EmployeeFile extends AbstractFileIO<Employee> {

    private final Set<String> empIDs = new HashSet<>();
    private final String FILE_NAME = "employees.txt";

    @Override
    protected String getFileName() {
        return FILE_NAME;
    }

    @Override
    public List<Employee> readFromFile() {
        empIDs.clear();
        return super.readFromFile();
    }

    @Override
    protected Employee dataToObject(String line) {
        String[] parts = line.split(",");
        if (parts.length < 7) {
            return null;
        }

        String id = parts[0].trim();
        String name = parts[1].trim();
        String roleStr = parts[2].trim();
        String salaryStr = parts[3].trim();
        String daysStr = parts[4].trim();
        String bonusStr = parts[5].trim();
        String statusStr = parts[6].trim();

        if (!EmployeesValid.isValidEmployeeId(id)) {
            return null;
        }
        // Detect duplicate IDs in file
        if (!empIDs.add(id)) {
            System.out.println("[Warning] Duplicate ID found in file: " + id);
            return null;
        }

        if (name.isEmpty()) {
            return null;
        }
        Role role = Role.convertFromString(roleStr);
        if (role == null) {
            return null;
        }

        double baseSalary;
        try {
            baseSalary = Double.parseDouble(salaryStr);
            if (baseSalary <= 0) {
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }

        int workingDays;
        try {
            workingDays = Integer.parseInt(daysStr);
            if (!EmployeesValid.isValidWorkingDays(workingDays)) {
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }

        double bonus;
        try {
            bonus = Double.parseDouble(bonusStr);
            if (bonus < 0) {
                return null;
            }
        } catch (NumberFormatException e) {
            return null;
        }

        if (!statusStr.equalsIgnoreCase(EmployeesValid.ACTIVE_STATUS)
                && !statusStr.equalsIgnoreCase(EmployeesValid.INACTIVE_STATUS)) {
            return null;
        }
        boolean active = statusStr.equalsIgnoreCase(EmployeesValid.ACTIVE_STATUS);

        return new Employee(id, name, role, baseSalary, workingDays, bonus, active);
    }

    @Override
    protected String toFileString(Employee e) {
        return String.format("%s, %s, %s, %.0f, %d, %.0f, %s",
                e.getId(), e.getName(), e.getRole().getDisplayName(),
                e.getBaseSalary(), e.getWorkingDays(), e.getBonus(), e.getStatus());
    }
}
