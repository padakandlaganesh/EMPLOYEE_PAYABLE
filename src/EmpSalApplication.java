import java.util.*;

abstract class Employee
{
    private int emp_id;
    private String name;

    Employee(int emp_id , String name)
    {
        this.emp_id = emp_id;
        this.name = name;
    }

    abstract double calculateSalary();

    public void getEmployeeDetails()
    {
        System.out.println("Employee Details are:-" + emp_id + " " + name);
    }
}

class FullTimeEmployee extends Employee
{
    double salary;

    FullTimeEmployee(int emp_id, String name , double salary)
    {
        super(emp_id, name);
        this.salary = salary;
    }

    public double calculateSalary()
    {
        return salary;
    }
}

class PartTimeEmployee extends Employee
{
    double salary;
    static int hourlyRate = 100;
    int hours;

    PartTimeEmployee(int emp_id, String name ,int hours)
    {
        super(emp_id, name);
        this.hours = hours;
    }
    
    public double calculateSalary()
    {
        salary = hourlyRate*hours;
        return salary;
    }
}

public class EmpSalApplication
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Employee E1 = new FullTimeEmployee(101,"babu",1000);
        double E1salary = E1.calculateSalary();
        System.out.println(E1salary);
        E1.getEmployeeDetails();

        System.out.println("=======================================================================");

        System.out.println("How many hours that E2 worked ?");
        int E2Hours = sc.nextInt();

        Employee E2 = new PartTimeEmployee(101,"raju", E2Hours);
        double E2salary = E2.calculateSalary();
        System.out.println(E2salary);

        E2.getEmployeeDetails();
    }
}

//Comment Lines

//comment lines from local