package bnp.streams;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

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
}
