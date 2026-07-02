abstract class Employee {
    abstract void calculateSalary();

    void companyName() {
        System.out.println("Employee Salary Details");
    }
}

class Developer extends Employee {
    void calculateSalary() {
        System.out.println("Developer Salary = 50000");
    }
}

class Manager extends Employee {
    void calculateSalary() {
        System.out.println("Manager Salary = 80000");
    }
}

public class bob{
    
    public static void main(String[] args) {

        Developer d = new Developer();
        d.companyName();
        d.calculateSalary();

        Manager m = new Manager();
        m.companyName();
        m.calculateSalary();
    }
}
        



