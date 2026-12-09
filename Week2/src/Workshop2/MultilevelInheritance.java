package Workshop2;

class Person {
    void displayInfo() {
        System.out.println("This is a person.");
    }
}

class Employee extends Person {
    void displayRole() {
        System.out.println("This person is an employee.");
    }
}

class Manager extends Employee {
    void displayDepartment() {
        System.out.println("This employee is a manager.");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {
        Manager manager = new Manager();
        manager.displayInfo();
        manager.displayRole();
        manager.displayDepartment();
    }
}