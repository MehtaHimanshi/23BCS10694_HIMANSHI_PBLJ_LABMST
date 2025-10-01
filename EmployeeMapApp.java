import java.util.HashMap;
class EmployeeNotFoundException extends Exception {
    public EmployeeNotFoundException(String message) {
        super(message);
    }
}
public class EmployeeMapApp {
    private HashMap<Integer, String> employees = new HashMap<>();
    public void addEmployee(int id, String name) {
        employees.put(id, name);
    }
    public String getEmployeeName(int id) throws EmployeeNotFoundException {
        if (!employees.containsKey(id)) {
            throw new EmployeeNotFoundException("Employee ID not found!");
        }
        return employees.get(id);
    }
    public void displayEmployees() {
        System.out.println("Employee Map: " + employees);
    }
    public static void main(String[] args) {
        EmployeeMapApp app = new EmployeeMapApp();
        System.out.println("Adding employees...");
        app.addEmployee(101, "John");
        app.addEmployee(102, "Jane");
        app.addEmployee(103, "Mike");
        app.displayEmployees();
        try {
            System.out.println("Name for ID 102: " + app.getEmployeeName(102));
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
        try {
            System.out.println("\nName for ID 999: " + app.getEmployeeName(999));
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
