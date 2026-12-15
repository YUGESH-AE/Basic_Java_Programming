package bnp.creationalDesignPattern;

public class BuilderMain {
  public static void main(String[] args) {
        Employee employee=new Employee.Builder()
                .id(101)
                .age(21)
                .name("yugesh")
                .salary(1000)
                .yearsOfExperience(1)
                .designation("dev")
                .build();
        System.out.println(employee);

    }
}

class Employee{
    private int id;
    private String name;
    private int age;
    private  int salary;
    private int yearsOfExperience;
    private String designation;

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", salary=" + salary +
                ", yearsOfExperience=" + yearsOfExperience +
                ", designation='" + designation + '\'' +
                '}';
    }

    private Employee(Builder builder) {
        this.id = builder.id;
        this.name = builder.name;
        this.age = builder.age;
        this.salary = builder.salary;
        this.yearsOfExperience = builder.yearsOfExperience;
        this.designation = builder.designation;
    }

    static class Builder{
        private int id;
        private String name;
        private int age;
        private  int salary;
        private int yearsOfExperience;
        private String designation;

        public Builder id(int id){
            this.id=id;
            return this;
        }
        public Builder name(String name){
            this.name=name;
            return this;
        }
        public Builder age(int age){
            this.age=age;
            return this;
        }
        public Builder salary(int salary){
            this.salary=salary;
            return this;
        }
        public Builder yearsOfExperience(int yearsOfExperience){
            this.yearsOfExperience=yearsOfExperience;
            return this;
        }
        public Builder designation(String designation){
            this.designation=designation;
            return this;
        }
        public Employee build(){
            return new Employee(this);
        }
    }
}
