
import controller.MountainList;
import controller.StudentList;
import java.util.List;
import model.Mountain;
import model.Student;
import util.Acceptable;
import util.Inputter;
import view.View;

public class Main {

    // ─────────────── Main ───────────────
    public static void main(String[] args) {
        int choice = 0;
        Inputter input = new Inputter();
        StudentList students = new StudentList();
        MountainList mountains = new MountainList();
        Main main = new Main();
        View viewer = new View();
        do {
            viewer.showMenu();
            choice = input.getInt("");
            switch (choice) {
                case 1:
                    main.newRegistration(students, mountains, input, viewer);
                    break;
                case 2:
                    main.updateRegistration(students, mountains, input, viewer);
                    break;
                case 3:
                    main.displayList(students, viewer);
                    break;
                case 4:
                    main.deleteRegistration(students, input, viewer);
                    break;
                case 5:
                    main.searchByName(students, input, viewer);
                    break;
                case 6:
                    main.filterByCampus(students, input, viewer);
                    break;
                case 7:
                    main.statistics(mountains, students);
                    break;
                case 8:
                    main.saveData(students);
                    break;
                case 9:
                    main.exit(students, input);
                    break;
                default:
                    System.out.println("This function is not available.");
            }
        } while (choice != 9);
    }

    // ─────────────── Feature 1: New Registration ───────────────
    private void newRegistration(StudentList students, MountainList mountains, Inputter input, View viewer) {
        System.out.println("\n--- New Registration ---");
        // Show available mountains
        viewer.showAllMountains(mountains.getMountains());
        String id = input.inputAndLoop("Enter Student ID to add: ", Acceptable.STUDENT_ID_VALID).toUpperCase();
        Student existing = students.searchByID(id);

        if (existing != null) {
            System.out.println("ID already exists!");
            return;
        }
        Student s = enterStudentInfo(input, mountains, null, id, false);
        if (students.add(s) == true) {
            System.out.println("Registration added successfully!");
        } else {
            System.out.println("Cannot add registration!");
        }
    }

    // ─────────────── Feature 2: Update ───────────────
    private void updateRegistration(StudentList students, MountainList mountains, Inputter input, View viewer) {
        System.out.println("\n--- Update Registration ---");
        String id = input.inputAndLoop("Enter Student ID to update: ", Acceptable.STUDENT_ID_VALID);
        Student existing = students.searchByID(id);

        if (existing == null) {
            System.out.println("This student has not registered yet.");
            return;
        }
        System.out.println("Current information:");
        viewer.showStudentInfo(existing);

        Student s = enterStudentInfo(input, mountains, existing, id, true);
        if (students.update(s)) {
            System.out.println("Registration updated successfully!");
        } else {
            System.out.println("Nothing to change!");
        }

    }

    // ─────────────── Feature 3: Display List ───────────────
    private void displayList(StudentList students, View viewer) {
        System.out.println("\n--- Registered StudentList ---");
        viewer.showAllStudents(students.getStudents());
    }

    // ─────────────── Feature 4: Delete ───────────────
    private void deleteRegistration(StudentList students, Inputter input, View viewer) {
        System.out.println("\n--- Delete Registration ---");
        String id = input.inputAndLoop("Enter Student ID to delete: ", Acceptable.STUDENT_ID_VALID);
        Student s = students.searchByID(id);
        if (s == null) {
            System.out.println("This student has not registered yet.");
            return;
        }
        viewer.showStudentInfo(s);
        String confirm = input.getString("Are you sure you want to delete this registration? (Y/N): ").trim();
        if (confirm.equalsIgnoreCase("Y")) {
            if (students.delete(id)) {
                System.out.println("The registration has been successfully deleted.");
            } else {
                System.out.println("The registration has been failed.");
            }
        } else {
            System.out.println("Deletion cancelled.");
        }
    }

    // ─────────────── Feature 5: Search by Name ───────────────
    private void searchByName(StudentList students, Inputter input, View viewer) {
        System.out.println("\n--- Search Participants by Name ---");
        String name = input.getString("Enter name or partial name: ").trim();
        List<Student> search = students.searchByName(name);
        if (search.isEmpty()) {
            System.out.println("No students have registered under this name.");
        } else {
            System.out.println("Registered StudentList Under name " + name + ":");
            viewer.showAllStudents(search);
        }
    }

    // ─────────────── Feature 6: Filter by Campus ───────────────
    private void filterByCampus(StudentList students, Inputter input, View viewer) {
        System.out.println("\n--- Filter by Campus ---");
        System.out.println("Campus codes: CE (Can Tho) | DE (Da Nang) | HE (Ha Noi) | SE (Ho Chi Minh) | QE (Quy Nhon)");
        String code = input.inputAndLoop("Enter campus code: ", Acceptable.CAMPUS_ID_VAILD);
        List<Student> filtered = students.filterByCampusCode(code);
        if (filtered.isEmpty()) {
            System.out.println("No students have registered under this campus.");
        } else {
            System.out.println("Registered StudentList Under campus " + code.toUpperCase() + ":");
            viewer.showAllStudents(filtered);
        }
    }

    // ─────────────── Feature 7: Statistics ───────────────
    private void statistics(MountainList mountains, StudentList students) {
        System.out.println("\n--- Statistics of Registration by Mountain Peak ---");
        System.out.println("---------------------------------------------------------");
        System.out.printf("%-25s | %-10s | %-15s\n", "Mountain", "Count", "Total Fee");
        System.out.println("---------------------------------------------------------");
        for (Mountain m : mountains.getMountains()) {
            int count = students.countStudentsByMountain(m.getMountainCode());
            if (count > 0) {
                System.out.printf("%-25s | %10d | %,15.0f\n", m.getMountainName(), count, students.getTotalFeeByMountain(m.getMountainCode()));
            }
        }

    }

    // ─────────────── Feature 8: Save ───────────────
    private void saveData(StudentList students) {
        System.out.println("\n--- Save Data ---");
        if (students.isSaved()) {
            System.out.println("No unsaved changes.");
        } else {
            students.saveToFile();
        }
    }

    // ─────────────── Feature 9: Exit ───────────────
    private void exit(StudentList students, Inputter input) {
        if (!students.isSaved()) {
            String ans = input.getString("You have unsaved changes. Save before exiting? (Y/N): ").trim();
            if (ans.equalsIgnoreCase("Y")) {
                students.saveToFile();
            }
        }
        System.out.println("Goodbye!");
        System.exit(0);
    }

    private Student enterStudentInfo(Inputter input, MountainList mountains, Student existingStudent, String existingID, boolean isUpdate) {
        String id = existingID;
        
        // ────── Name ──────
        String name = isUpdate
                ? input.inputUpdate("Name", Acceptable.NAME_VALID)
                : input.inputAndLoop("Name [2-20 chars]: ", Acceptable.NAME_VALID);

        // ────── Phone ──────
        String phone = isUpdate
                ? input.inputUpdate("Phone number", Acceptable.PHONE_VALID)
                : input.inputAndLoop("Phone number [10 digits]: ",
                        Acceptable.PHONE_VALID);

        // ────── Email ──────
        String email = isUpdate
                ? input.inputUpdate("Email", Acceptable.EMAIL_VALID)
                : input.inputAndLoop("Email address: ", Acceptable.EMAIL_VALID);

        // ────── Mountain Code ──────
        String mountainCode = null;
        while (true) {
            String prompt = isUpdate
                    ? "Mountain Code (Enter to keep old value): "
                    : "Mountain Code (from MountainList.csv): ";

            String tmp = input.getString(prompt);
            if (tmp.isEmpty()) {
                mountainCode = "";
                break;
            }
            if (mountains.findByCode(tmp) != null) {
                mountainCode = tmp;
                break;
            }
            System.out.println("Invalid mountain code! Re-enter ...");
        }

        // ────── Tuition Fee ──────
        double fee;
        if (!isUpdate) {
            fee = input.getFee("Tuition Fee: ", phone);
        } else {
            fee = input.getFeeForUpdate("Tuition Fee (Enter to keep old value): ", existingStudent.getTuitionFee());
        }

        return new Student(id, name, phone, email, mountainCode, fee);
    }

}
