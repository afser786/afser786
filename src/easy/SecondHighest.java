package easy;

import java.util.Comparator;
import java.util.List;

public class SecondHighest {
    static void main() {
        record Employee(String name, int age, double salary,int id){}

        List<Employee> employeeList=List.of(
                new Employee("Afser",25,56000,1),
                new Employee("Shubham",25,25000,2),
                new Employee("Ritk",26,55000,3),
                new Employee("Shub",25,57000,4),
                new Employee("Raju",25,58000,5),
                new Employee("girl",25,59000,1)
        );
        double secondHighest=employeeList.stream()
                .map(Employee::salary)
                .sorted(Comparator.reverseOrder())
                .distinct()
                .skip(1)
                .findFirst()
                .orElseThrow(()-> new RuntimeException("No second highest salary found"));
                //System.out.println(secondHighest);

                employeeList.stream()
                        .filter(x->x.salary==secondHighest)
                        .forEach(System.out::println);

    }
}
