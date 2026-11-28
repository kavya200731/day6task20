
import java.sql.SQLException;
import java.util.List;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public boolean addEmployee(Employee emp) throws SQLException {

        if (emp.getEmpId() <= 0 ||
            emp.getEmpName().trim().isEmpty() ||
            emp.getDepartment().trim().isEmpty() ||
            emp.getSalary() < 0) {

            throw new IllegalArgumentException("Invalid employee details!");
        }

        return dao.addEmployee(emp);
    }

    public List<Employee> viewEmployees() throws SQLException {
        return dao.getAllEmployees();
    }

    public Employee searchEmployee(int id) throws SQLException {
        return dao.getEmployee(id);
    }

    public boolean updateEmployee(int id, String name,
                                  String department) throws SQLException {

        if (name.trim().isEmpty() || department.trim().isEmpty()) {
            throw new IllegalArgumentException("Name and department required!");
        }

        return dao.updateEmployee(id, name, department);
    }

    public boolean updateSalary(int id, double salary)
            throws SQLException {

        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative!");
        }

        return dao.updateSalary(id, salary);
    }

    public boolean deleteEmployee(int id) throws SQLException {
        return dao.deleteEmployee(id);
    }

    public List<Employee> departmentReport(String department)
            throws SQLException {
        return dao.getByDepartment(department);
    }

    public Employee highestPaid() throws SQLException {
        return dao.getHighestPaidEmployee();
    }

    public double averageSalary() throws SQLException {
        return dao.getAverageSalary();
    }
}
