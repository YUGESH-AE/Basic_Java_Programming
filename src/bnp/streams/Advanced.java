package bnp.streams;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.*;
import java.util.stream.Stream;

public class Advanced {

    public static void main(String[] args) {

    }

    public static List<Integer> flattenList(List<List<Integer>> nestedList) {

        return nestedList
                .stream()
                .flatMap(Collection::stream)
                .toList();
    }

    public static String convertToCommaSeparated(List<String> words) {

        return words.stream()
                .collect(
                        Collectors.joining(",")
                );
    }

    //important
    public static Map<Integer, Employee> convertEmployeesToMap(
            List<Employee> employees) {

        return employees.stream()
                .collect(Collectors.toMap(
                        Employee::getId,
                        Function.identity()
                ));
    }

    //important
    public static Map<String, Employee> convertEmployeesToMapByDepartment(
            List<Employee> employees) {

        return employees
                .stream()
                .collect(
                        Collectors.toMap(
                                Employee::getDepartment,
                                Function.identity(),
                                (existing,replacement)->
                                        existing.getSalary()>replacement.getSalary()?existing:replacement
                        )
                );
    }

    public static Map<Boolean, List<Employee>> partitionEmployeesBySalary(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.partitioningBy(
                                e->e.getSalary()>=70000
                        )
                );
    }

    public static Optional<Employee> findHighestPaidEmployeeUsingMax(
            List<Employee> employees) {

        return employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    public static Optional<Double> findSecondHighestSalary(
            List<Employee> employees) {

        return employees.stream()
                .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                .map(Employee::getSalary)
                .distinct()
                .skip(1)
                .findFirst();

    }

    public static Map<String, Long> countEmployeesByDepartmentUsingGrouping(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.counting()
                        )
                );
    }
    //important
    public static Map<String, List<String>> getEmployeeNamesByDepartment(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.mapping(
                                        Employee::getName,
                                        Collectors.toList()
                                )
                        )
                );
    }
    //important
    public static Map<String, Optional<Employee>> findHighestPaidEmployeeByDepartmentUsingMaxBy(
            List<Employee> employees) {

        return employees.stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.collectingAndThen(
                                        Collectors.maxBy(
                                                Comparator.comparingDouble(Employee::getSalary)
                                        ),
                                        Function.identity()
                                )
                        )
                );
    }

    public static Optional<String> findLongestString(List<String> words) {

        return words
                .stream()
                .max(Comparator.comparingInt(String::length));
    }
    public static Optional<String> findShortestString(List<String> words) {

        return words
                .stream()
                .min(Comparator.comparingInt(String::length));
    }

    //important
    public static List<Integer> mergeAndRemoveDuplicates(
            List<Integer> list1, List<Integer> list2) {

        return Stream.concat(list1.stream(),list2.stream())
                .distinct()
                .toList();
    }

    //important
    public static Set<Character> findCommonCharacters(
            String first, String second) {

        Set<Character>set=second.chars()
                .mapToObj(c->(char)c)
                .collect(Collectors.toSet());

        return first.chars()
                .mapToObj(c->(char)c)
                .filter(set::contains)
                .collect(Collectors.toSet());
    }

    public static boolean areAllNumbersPositive(List<Integer> numbers) {

        return numbers
                .stream()
                .allMatch(n->n>0);
    }

    public static boolean hasNegativeNumber(List<Integer> numbers) {

        return numbers.stream()
                .allMatch(n->n<0);
    }
    public static boolean hasNoZero(List<Integer> numbers) {

        return numbers.stream()
                .noneMatch(n->n!=0);
    }

    public static Optional<Integer> findFirstEvenNumber(List<Integer> numbers) {

        return numbers.stream()
                .filter(n->n%2==0)
                .findFirst();
    }

    public static Map<Integer, Long> countFrequencyUsingToMap(
            List<Integer> numbers) {

        return numbers.stream()
                .collect(
                        Collectors.toMap(
                                Function.identity(),
                                n->1L,
                                (existing,replacement)->existing+replacement
                        ));
    }

    public static Map<String, Double> calculateSalarySumByDepartment(
            List<Employee> employees) {

        return employees
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.summingDouble(Employee::getSalary)
                        )
                );
    }
    public static double calculateAverageSalaryUsingCollector(
            List<Employee> employees) {

        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .average().orElse(0.0);
    }

    public static Optional<Double> findHighestSalaryUsingReduce(
            List<Employee> employees) {

        return employees
                .stream().map(Employee::getSalary)
                .reduce(Double::max);
    }

    public static List<String> removeNullValues(List<String> values) {

        return values.stream()
                .filter(Objects::nonNull)
                .toList();
    }

    //important
    public static Map<String, List<String>> getDepartmentEmployeeNames(
            List<Employee> employees) {

        return employees
                .stream()
                .collect(
                        Collectors.groupingBy(
                                Employee::getDepartment,
                                Collectors.mapping(
                                        Employee::getName,
                                        Collectors.toList()
                                )
                        )
                );
    }

    public static Optional<Double> findNthHighestSalary(
            List<Employee> employees, int n) {

        return employees
                .stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(n-1)
                .findFirst();

    }
}
