package EqualsAndHashCode;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Employee e1=new Employee(101,"yugesh");
        Employee e2=new Employee(101,"yugesh");
        System.out.println(e1);
        System.out.println(e2);
        System.out.println("==:"+(e1==e2));
        System.out.println("equals:"+(e1.equals(e2)));

        Set<Employee> set=new HashSet<>();
        set.add(e1);
        set.add(e2);
        System.out.println(set);
    }
}

class Employee{
    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }
}