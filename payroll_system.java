import java.util.*;

// Employee class for encapsulation
class Employee {
    private String name;
    private boolean isActive;
    private double ctc;
    private boolean hasInsurance;
    private int daysWorked;

    public Employee(String name, boolean isActive, double ctc, boolean hasInsurance, int daysWorked) {
        this.name = name;
        this.isActive = isActive;
        this.ctc = ctc;
        this.hasInsurance = hasInsurance;
        this.daysWorked = daysWorked;
    }

    // Getters
    public String getName() { return name; }
    public boolean isActive() { return isActive; }
    public double getCtc() { return ctc; }
    public boolean hasInsurance() { return hasInsurance; }
    public int getDaysWorked() { return daysWorked; }
}

// Interface for abstraction and polymorphism
interface SalaryCalculator {
    double calculateNetSalary(Employee employee);
}

// Concrete implementation for full-time employees
class FullTimeSalaryCalculator implements SalaryCalculator {
    @Override
    public double calculateNetSalary(Employee employee) {
        double basic = employee.getCtc() / 2;
        double hra = (basic * 40) / 100;
        double pf = (basic * 12) / 100;
        double esi = 0;
        double tds = 0;
        double gross = basic + hra;

        if (employee.hasInsurance()) {
            esi = (gross * 0.75) / 100;
        }

        double deductions = pf + esi + tds;
        return gross - deductions;
    }
}

// Concrete implementation for pro-rata employees
class ProRataSalaryCalculator implements SalaryCalculator {
    @Override
    public double calculateNetSalary(Employee employee) {
        double perDay = employee.getCtc() / 31;
        return perDay * employee.getDaysWorked();
    }
}

// Payslip class for better organization
class Payslip {
    public static void print(Employee employee, double netSalary) {
        System.out.println("\n------ PAYSLIP ------");
        System.out.println("Employee Name : " + employee.getName());
        System.out.println("Status        : " + (employee.isActive() ? "Active" : "Inactive"));
        System.out.println("CTC           : " + employee.getCtc());
        System.out.println("Insurance     : " + (employee.hasInsurance() ? "Yes" : "No"));

        if (!employee.isActive()) {
            System.out.println("Days Worked   : " + employee.getDaysWorked());
        }

        System.out.println("---------------------");
        System.out.println("Net Salary    : " + netSalary);
        System.out.println("---------------------");
    }
}

// Main salary system class
class SalarySystem {
    private SalaryCalculator calculator;

    public SalarySystem(SalaryCalculator calculator) {
        this.calculator = calculator;
    }

    public double calculateSalary(Employee employee) {
        return calculator.calculateNetSalary(employee);
    }

    public void generatePayslip(Employee employee) {
        double netSalary = calculateSalary(employee);
        Payslip.print(employee, netSalary);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter employee name: ");
        String name = sc.nextLine();

        System.out.print("Enter active status (true/false): ");
        boolean isActive = sc.nextBoolean();

        int daysWorked = 31;
        if (!isActive) {
            System.out.print("Enter number of days worked: ");
            daysWorked = sc.nextInt();
        }

        System.out.print("Enter CTC: ");
        double ctc = sc.nextDouble();

        System.out.print("Enter insurance status (true/false): ");
        boolean hasInsurance = sc.nextBoolean();

        Employee employee = new Employee(name, isActive, ctc, hasInsurance, daysWorked);

        SalaryCalculator calculator;
        if (isActive) {
            calculator = new FullTimeSalaryCalculator();
        } else {
            calculator = new ProRataSalaryCalculator();
        }

        SalarySystem salarySystem = new SalarySystem(calculator);
        salarySystem.generatePayslip(employee);

        sc.close();
    }
}