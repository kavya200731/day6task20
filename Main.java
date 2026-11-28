
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static EmployeeService service = new EmployeeService();

    // Read integer safely
    public static int readInt(String message) {

        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }

    // Read salary safely
    public static double readDouble(String message) {

        while (true) {
            try {
                System.out.print(message);
                double value = Double.parseDouble(sc.nextLine().trim());

                if (Double.isFinite(value)) {
                    return value;
                }

                System.out.println("Enter a valid salary!");
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid amount!");
            }
        }
    }

    // Display one employee
    public static void displayEmployee(Employee emp) {

        System.out.println("Employee ID: " + emp.getEmpId());
        System.out.println("Name: " + emp.getEmpName());
        System.out.println("Department: " + emp.getDepartment());
        System.out.println("Salary: " + emp.getSalary());
    }

    // Display multiple employees
    public static void displayEmployees(List<Employee> list) {

        if (list.isEmpty()) {
            System.out.println("No Employees Found!");
            return;
        }

        System.out.println("\nID\tName\tDepartment\tSalary");

        for (Employee emp : list) {
            System.out.println(
                emp.getEmpId() + "\t" +
                emp.getEmpName() + "\t" +
                emp.getDepartment() + "\t" +
                emp.getSalary()
            );
        }
    }

    public static void main(String[] args) {

        // Check database connection
        try (Connection con = DBConnection.getConnection()) {
            System.out.println("Database Connected Successfully!");
        } catch (SQLException e) {
            System.out.println("Database Connection Failed: " +
                e.getMessage());
            return;
        }

        int choice;

        do {
            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Search Employee");
            System.out.println("4. Update Employee Details");
            System.out.println("5. Update Employee Salary");
            System.out.println("6. Delete Employee");
            System.out.println("7. Display Employees by Department");
            System.out.println("8. Display Highest Paid Employee");
            System.out.println("9. Display Average Salary");
            System.out.println("10. Exit");

            choice = readInt("\nEnter Your Choice: ");

            try {

                switch (choice) {

                    // 1. Add Employee
                    case 1:

                        int id = readInt("Enter Employee ID: ");

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        double salary = readDouble("Enter Salary: ");

                        Employee emp = new Employee(
                            id, name, dept, salary
                        );

                        if (service.addEmployee(emp)) {
                            System.out.println("Employee Added Successfully!");
                        }

                        break;

                    // 2. View All Employees
                    case 2:

                        System.out.println("\nAll Employee Details:");
                        displayEmployees(service.viewEmployees());

                        break;

                    // 3. Search Employee
                    case 3:

                        int searchId = readInt("Enter Employee ID: ");

                        Employee found = service.searchEmployee(searchId);

                        if (found != null) {
                            System.out.println("\nEmployee Found:");
                            displayEmployee(found);
                        } else {
                            System.out.println("Employee Not Found!");
                        }

                        break;

                    // 4. Update Employee Details
                    case 4:

                        int updateId = readInt("Enter Employee ID: ");

                        System.out.print("Enter New Name: ");
                        String newName = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String newDept = sc.nextLine();

                        if (service.updateEmployee(
                                updateId, newName, newDept)) {

                            System.out.println("Employee Details Updated!");
                        } else {
                            System.out.println("Employee Not Found!");
                        }

                        break;

                    // 5. Update Employee Salary
                    case 5:

                        int salaryId = readInt("Enter Employee ID: ");

                        double newSalary =
                            readDouble("Enter New Salary: ");

                        if (service.updateSalary(salaryId, newSalary)) {
                            System.out.println("Salary Updated Successfully!");
                        } else {
                            System.out.println("Employee Not Found!");
                        }

                        break;

                    // 6. Delete Employee
                    case 6:

                        int deleteId = readInt("Enter Employee ID: ");

                        if (service.deleteEmployee(deleteId)) {
                            System.out.println("Employee Deleted Successfully!");
                        } else {
                            System.out.println("Employee Not Found!");
                        }

                        break;

                    // 7. Display Employees by Department
                    case 7:

                        System.out.print("Enter Department: ");
                        String department = sc.nextLine();

                        displayEmployees(
                            service.departmentReport(department)
                        );

                        break;

                    // 8. Highest Paid Employee
                    case 8:

                        Employee highest = service.highestPaid();

                        if (highest != null) {
                            System.out.println("\nHighest Paid Employee:");
                            displayEmployee(highest);
                        } else {
                            System.out.println("No Employees Available!");
                        }

                        break;

                    // 9. Average Salary
                    case 9:

                        System.out.println(
                            "Average Salary: " +
                            service.averageSalary()
                        );

                        break;

                    // 10. Exit
                    case 10:

                        System.out.println("Thank You! Exiting System.");
                        break;

                    default:

                        System.out.println("Invalid Choice! Try Again.");
                }

            } catch (SQLException e) {

                System.out.println("Database Error: " + e.getMessage());

            } catch (IllegalArgumentException e) {

                System.out.println("Invalid Input: " + e.getMessage());
            }

        } while (choice != 10);

        sc.close();
    }
}
