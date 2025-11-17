package payRoll.employee;
import payRoll.util.SalaryCalculator;

public class Employee{
    String name;
    int id;
    double salary;

    public Employee() {
    }

    public Employee(String name, int id, double salary) {
        this.name = name;
        this.id = id;
        this.salary = salary;
    }

    public void displayEmployeeDetails(){
        System.out.println("Employee ID: " + id);
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + salary);
        SalaryCalculator calc = new  SalaryCalculator();
        double netSal = calc.calculateNetSalary(salary);
        System.out.println("Net Salary: " + netSal);
    }


   


}
