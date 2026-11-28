
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    // 1. Add Employee
    public boolean addEmployee(Employee emp) throws SQLException {

        String query = "INSERT INTO employees VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getEmpName());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());

            return ps.executeUpdate() > 0;
        }
    }

    // 2. View All Employees
    public List<Employee> getAllEmployees() throws SQLException {

        List<Employee> list = new ArrayList<>();

        String query = "SELECT * FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Employee(
                    rs.getInt("emp_id"),
                    rs.getString("emp_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                ));
            }
        }

        return list;
    }

    // 3. Search Employee
    public Employee getEmployee(int id) throws SQLException {

        String query = "SELECT * FROM employees WHERE emp_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    );
                }
            }
        }

        return null;
    }

    // 4. Update Employee Details
    public boolean updateEmployee(int id, String name,
                                  String department) throws SQLException {

        String query =
            "UPDATE employees SET emp_name = ?, department = ? " +
            "WHERE emp_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, name);
            ps.setString(2, department);
            ps.setInt(3, id);

            return ps.executeUpdate() > 0;
        }
    }

    // 5. Update Employee Salary
    public boolean updateSalary(int id, double salary)
            throws SQLException {

        String query =
            "UPDATE employees SET salary = ? WHERE emp_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setDouble(1, salary);
            ps.setInt(2, id);

            return ps.executeUpdate() > 0;
        }
    }

    // 6. Delete Employee
    public boolean deleteEmployee(int id) throws SQLException {

        String query = "DELETE FROM employees WHERE emp_id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;
        }
    }

    // 7. Display Employees by Department
    public List<Employee> getByDepartment(String department)
            throws SQLException {

        List<Employee> list = new ArrayList<>();

        String query =
            "SELECT * FROM employees WHERE department = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, department);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    list.add(new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("emp_name"),
                        rs.getString("department"),
                        rs.getDouble("salary")
                    ));
                }
            }
        }

        return list;
    }

    // 8. Display Highest Paid Employee
    public Employee getHighestPaidEmployee() throws SQLException {

        String query =
            "SELECT * FROM employees ORDER BY salary DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return new Employee(
                    rs.getInt("emp_id"),
                    rs.getString("emp_name"),
                    rs.getString("department"),
                    rs.getDouble("salary")
                );
            }
        }

        return null;
    }

    // 9. Display Average Salary
    public double getAverageSalary() throws SQLException {

        String query = "SELECT AVG(salary) AS average_salary FROM employees";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble("average_salary");
            }
        }

        return 0;
    }
}
