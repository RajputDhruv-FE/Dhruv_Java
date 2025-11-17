package payRoll.util;

public class SalaryCalculator{
    public double claculatateHRA(double basicSalary){
        return basicSalary * 0.2;
    }
    //DA
    public double claculatateDA(double basicSalary){
        return basicSalary * 0.1;
    }
    // Bonus
    public double claculatateBonus(double basicSalary){
        return basicSalary * 0.05;
    }
    //net salary
    public double calculateNetSalary(double basicSalary){
        double hra = claculatateHRA(basicSalary);
        double da = claculatateDA(basicSalary);
        double bonus = claculatateBonus(basicSalary);
        return basicSalary + hra + da + bonus;
    }
}