import payRoll.employee.Employee;


public class PayRollMain{
     public static void main(String[] args) {
        Employee emp = new Employee("John Doe", 101, 50000);
        emp.displayEmployeeDetails();
    }
}