import java.util.List;

public class EmployeeService {

    private EmployeeDAO dao = new EmployeeDAO();

    public boolean addEmployee(Employee e) throws Exception {

        if (e.getSalary() <= 0) {
            System.out.println("Invalid salary!");
            return false;
        }

        return dao.insertEmployee(e);
    }

    public List<Employee> getAllEmployees() throws Exception {
        return dao.getAllEmployees();
    }

    public Employee searchEmployee(int id) throws Exception {
        return dao.searchEmployee(id);
    }

    public boolean updateSalary(int id, double salary) throws Exception {

        if (salary <= 0) {
            System.out.println("Invalid salary!");
            return false;
        }

        return dao.updateSalary(id, salary);
    }

    public boolean deleteEmployee(int id) throws Exception {
        return dao.deleteEmployee(id);
    }
}
