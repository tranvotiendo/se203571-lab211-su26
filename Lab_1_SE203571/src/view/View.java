package view;

import java.util.List;
import model.Mountain;
import model.Student;

public class View {

    public void showMenu() {
        System.out.println("\n========================================");
        System.out.println("  Mountain Hiking Challenge Registration");
        System.out.println("========================================");
        System.out.println("  1. New Registration");
        System.out.println("  2. Update Registration Information");
        System.out.println("  3. Display Registered List");
        System.out.println("  4. Delete Registration Information");
        System.out.println("  5. Search Participants by Name");
        System.out.println("  6. Filter Data by Campus");
        System.out.println("  7. Statistics of Registration by Location");
        System.out.println("  8. Save Data to File");
        System.out.println("  9. Exit");
        System.out.println("========================================");
        System.out.print("Your choice: ");
    }

    public void showAllMountains(List<Mountain> mountains) {
        System.out.println("----------------------------------------------------------------------");
        System.out.printf("%-6s | %-25s | %-15s | %s%n", "Code", "Mountain", "Province", "Description");
        System.out.println("----------------------------------------------------------------------");
        for (Mountain m : mountains) {
            System.out.println(m);
        }
        System.out.println("----------------------------------------------------------------------");
    }

    public void showAllStudents(List<Student> result) {
        if (result.isEmpty()) {
            System.out.println("No students have registered yet.");
            return;
        }
        System.out.println("--------------------------------------------------------------------------------");
        System.out.printf("%-10s | %-18s | %-12s | %-8s | %-12s\n", "ID", "Name", "Phone", "M.Code", "Fee");
        System.out.println("--------------------------------------------------------------------------------");
        for (Student s : result) {
            System.out.println(s);
        }
    }

    public void showStudentInfo(Student s) {
        System.out.printf(
                "-----------------------------------------------------\n"
                + "Student ID : %s\n"
                + "Name       : %s\n"
                + "Phone      : %s\n"
                + "Email      : %s\n"
                + "Mountain   : %s\n"
                + "Fee        : %,.0f VND\n"
                + "-----------------------------------------------------\n",
                s.getId(), s.getName(), s.getPhone(), s.getEmail(), s.getMountainCode(), s.getTuitionFee());
    }
}
