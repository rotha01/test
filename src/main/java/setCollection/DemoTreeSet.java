package setCollection;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Locale;
import java.util.Set;
import java.util.TreeSet;

@Data
@AllArgsConstructor
class Employee implements Comparable<Employee>{

    private int id;
    private String name;
    private double salary;

    @Override
    public int compareTo(Employee o) {
        return this.id - o.id;
    }
}

public class DemoTreeSet {
    public static void main(String[] args) {
        Employee emp1 = new Employee(1,"Dara",2500.0);
        Employee emp3 = new Employee(3,"Bopha",1500.0);
        Employee emp2 = new Employee(2,"Kanha",3500.0);

        TreeSet<Employee> employees = new TreeSet<Employee>(
                Set.of(emp1,emp3,emp2)
        );
        System.out.println(employees);

        //stream api
        employees.stream()
                .filter(employee -> employee.getName().startsWith("D"))
                .forEach(System.out::println);
    }
}
