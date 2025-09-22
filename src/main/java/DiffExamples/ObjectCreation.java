package DiffExamples;

import java.util.function.Supplier;

class Employee {
    String name;
    Employee(String name){ this.name=name; }
}

public class ObjectCreation {
    public static void main(String[] args) {
        Supplier<Employee> empSupplier = () -> new Employee("Rasheed");
        Employee emp = empSupplier.get();
        System.out.println("Employee created: " + emp.name);
    }
}
