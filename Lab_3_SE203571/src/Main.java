
import controller.handler.EmployeeHandler;
import controller.handler.ProgramHandler;
import controller.manager.EmployeeManager;
import util.EmployeesInputter;
import util.Inputter;
import view.View;

public class Main {

    public static void main(String[] args) {
        Inputter input = new Inputter();
        EmployeesInputter empInput = new EmployeesInputter(input);
        EmployeeManager empManager = new EmployeeManager();
        View view = new View();
        EmployeeHandler employee = new EmployeeHandler();
        ProgramHandler program = new ProgramHandler();

        int choice;
        do {
            view.showMenu();
            choice = input.getIntInRange("", 1, 9);
            System.out.println();
            switch (choice) {
                case 1:
                    program.loadData(empManager, view);
                    break;
                case 2:
                    employee.addEmployee(empManager, empInput, input, view);
                    break;
                case 3:
                    employee.updateEmployee(empManager, empInput, input, view);
                    break;
                case 4:
                    employee.removeEmployee(empManager, empInput, input, view);
                    break;
                case 5:
                    employee.searchEmployee(empManager, empInput, input, view);
                    break;
                case 6:
                    employee.calculatePayroll(empManager, view);
                    break;
                case 7:
                    employee.displayEmployees(empManager, view);
                    break;
                case 8:
                    program.saveData(empManager, view);
                    break;
                case 9:
                    program.quit(empManager, input, view);
                    break;
                default:
                    view.showError("Invalid option!");
            }
        } while (choice != 9);
    }
}
