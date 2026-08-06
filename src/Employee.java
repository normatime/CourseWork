import java.util.Objects;

public class Employee {

    public Employee(String firstName, String lastName, String middleName, int department, double salary, int id) {

        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.middleName = middleName;
        this.department = department;
        this.salary = salary;

    }

    private String firstName;
    private String lastName;
    private String middleName;
    private int department;
    private double salary;
    private int id;

    @Override
    public String toString() {

        return "Идентификатор - " + getId() + "; Имя - " + getFirstName() + "; Фамилия - " + getLastName() + "; Отчество - " + getMiddleName() + "; Отдел - " + getDepartment() + "; Зарплата - " + getSalary();

    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return this.salary == employee.salary;
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public String getMiddleName() {
        return this.middleName;
    }

    public int getId() {
        return this.id;
    }

    public int getDepartment() {
        return this.department;
    }

    public double getSalary() {
        return this.salary;
    }

    public void setDepartment(int department) {
        this.department = department;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getFullName() {
        return firstName + " " + lastName + " " +   middleName;
    }
    public void printShortInfo() {
        System.out.println(getLastName() + " " + getFirstName() + " " + getMiddleName() + "; Заработная плата: " + getSalary());

    }


}
