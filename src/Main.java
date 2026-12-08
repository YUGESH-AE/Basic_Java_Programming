import java.util.Objects;

public class Main {

    public static void main(String[] args) {

        Employee e1=new Employee(101);
        Employee e2=new Employee(101);
        System.out.println(e1.hashCode()+" "+e2.hashCode());
        System.out.println(e1.equals(e2));
    }


}

class Employee{
    private int id;

    public Employee(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}