class Employee {
    String name, address, jobTitle;
    double salary;

    public Employee(String name, String address, String jobTitle, double salary) {
        this.name = name;
        this.address = address;
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    double calculateBonus() {
        return salary * 0.1;
    }

    void performanceReport() {
        System.out.println(name + "'s performance report...");
    }

    void manageProject(String project) {
        System.out.println(name + " is managing " + project);
    }
}

class Manager extends Employee {
    public Manager(String name, String address, double salary) {
        super(name, address, "Manager", salary);
    }
}

class Developer extends Employee {
    public Developer(String name, String address, double salary) {
        super(name, address, "Developer", salary);
    }
}

class Programmer extends Employee {
    public Programmer(String name, String address, double salary) {
        super(name, address, "Programmer", salary);
    }
}

public class Company {
    public static void main(String[] args) {
        Manager m = new Manager("Rohit", "Delhi", 80000);
        m.performanceReport();
        System.out.println("Bonus: " + m.calculateBonus());
        m.manageProject("AI");

        Developer d = new Developer("Ankit", "Mumbai", 60000);
        d.performanceReport();
        System.out.println("Bonus: " + d.calculateBonus());
    }
}
