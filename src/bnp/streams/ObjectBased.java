package bnp.streams;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ObjectBased {

    public static void main(String[] args) {

        List<Employee> employees = List.of(
                new Employee(1, "Arun", "IT", 60000, 26),
                new Employee(2, "Bala", "HR", 45000, 29),
                new Employee(3, "Charan", "IT", 85000, 28),
                new Employee(4, "David", "Finance", 70000, 32),
                new Employee(5, "Ezhil", "HR", 55000, 25),
                new Employee(6, "Feroz", "Finance", 90000, 30),
                new Employee(7, "Ganesh", "IT", 75000, 27),
                new Employee(8, "Hari", "Finance", 65000, 35),
                new Employee(9, "Indhu", "HR", 80000, 31),
                new Employee(10, "John", "IT", 50000, 24)
        );
    }

    //important
    public static Optional<Employee> findHighestPaidEmployee(List<Employee> employees) {

        return employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }
    public static Optional<Employee> findSecondHighestPaidEmployee(
            List<Employee> employees) {

        return employees
                .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .skip(1)
                .findFirst();
    }
    public static Optional<Employee> findLowestPaidEmployee(
            List<Employee> employees) {

        return employees.stream().min(Comparator.comparingDouble(Employee::getSalary));
    }

    public static List<Employee> findEmployeesEarningMoreThan50000(
            List<Employee> employees) {

        return employees.stream()
                .filter(e->e.getSalary()>50000)
                .toList();
    }

    public static List<Employee> sortEmployeesBySalaryAscending(
            List<Employee> employees) {

        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary))
                .toList();
    }
    public static List<Employee> sortEmployeesBySalaryDescending(
            List<Employee> employees) {

        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .toList();
    }

    public static List<Employee> sortEmployeesByName(
            List<Employee> employees) {

        return employees.stream()
                .sorted(Comparator.comparing(Employee::getName))
                .toList();
    }

    //important
    public static Map<String, Employee> findHighestPaidEmployeeByDepartment(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                  Collectors.groupingBy(
                          Employee::getDepartment,
                          Collectors.collectingAndThen(
                                  Collectors.maxBy(
                                          Comparator.comparingDouble(Employee::getSalary)
                                  ),
                                  Optional::get
                          )
                  )
                );


    }

    public static Map<String, Employee> findLowestPaidEmployeeByDepartment(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.minBy(
                                                Comparator.comparingDouble(Employee::getSalary)
                                        ),
                                        Optional::get
                                )
                        )
                );
    }

    //important
    public static double calculateAverageSalary(List<Employee> employees) {

        return employees.stream()
                .map(Employee::getSalary)
                .mapToDouble(Double::doubleValue)
                .average().orElse(0.0);
    }

    //important
    public static Map<String, Double> calculateAverageSalaryByDepartment(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        )
                );
    }
    public static Map<String, Long> countEmployeesByDepartment(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        )
                );
    }
    public static Map<String, List<Employee>> groupEmployeesByDepartment(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(Employee::getDepartment)
                );
    }

    public static List<Employee> findEmployeesAboveDepartmentAverage(
            List<Employee> employees) {
        Map<String,Double>averageMap=employees
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(Employee::getSalary)
                        )
                );

        return employees.stream()
                .filter(e->e.getSalary()>averageMap.get(e.getDepartment()))
                .toList();

    }

    //important
    public static Map<String, Employee> findSecondHighestPaidEmployeeByDepartment(
            List<Employee> employees) {

        return employees
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.toList(),
                                        list->list.stream()
                                                .sorted(
                                                       Comparator.comparingDouble(Employee::getSalary)
                                                               .reversed()
                                                )
                                                .skip(1)
                                                .findFirst()
                                                .orElseThrow()
                                )
                        )
                );
    }

    public static List<Employee> findTopThreeHighestPaidEmployees(
            List<Employee> employees) {

        return employees
                .stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .limit(3)
                .toList();
    }
    //imortant
    public static Map<String, Employee> findYoungestEmployeeByDepartment(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.minBy(
                                                Comparator.comparingInt(Employee::getAge)

                                        ),Optional::get
                                )
                        )
                );
    }
    public static List<Employee> findEmployeesByNameStartingWith(
            List<Employee> employees, char letter) {

        return employees.stream()
                .filter(e->e.getName().startsWith(String.valueOf(letter)))
                .toList();
    }

    public static String findDepartmentWithHighestAverageSalary(
            List<Employee> employees) {

        return employees
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.averagingDouble(
                                        Employee::getSalary
                                )
                        )
                ).entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(null);
    }

    //important
    public static Map<String, Double> calculateTotalSalaryByDepartment(
            List<Employee> employees) {

        return employees
                .stream()
                .collect(
                        Collectors
                                .groupingBy(
                                        Employee::getDepartment,
                                        Collectors.summingDouble(Employee::getSalary)
                                )
                );
    }



}
