package listCollection;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class DemoEmp {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        Employee employee1 = new Employee("1", UUID.randomUUID(),"Jame","jame@email.com","1234",LocalDate.of(1999,12,12));
        Employee employee2 = new Employee("2", UUID.randomUUID(),"Jonh","jonh@email.com","1234",LocalDate.of(1999,12,12));
//        employee.setId(1);
//        employee.setName("James");
//        employee.setEmail("rotha@email.com");
//        employee.setPassword("123456");
//        employees.add(employee)
//        employee.setDatOfBirth(LocalDate.of(1989, 12, 12));
//        employee.setUuid();
        employees.add(employee1);
        employees.add(employee2);

        for (Employee employee : employees) {
            System.out.println(employee);
        }
        // find user  by id
//        for (Employee employee : employees) {
//            if(employee.getId().equals("1")){
//                employees.removeif()
//                System.out.println(employee);
//            }
//            System.out.println(employees.size());
//        }

        System.out.println("==========================================");
        employees.removeIf(employee -> employee.getId().equals("1"));
        for (Employee employee : employees) {
            System.out.println(employee);
        }

    }
}
