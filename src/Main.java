//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//
        EmployeeBook employeeBook = new EmployeeBook();
        for (int i = 0; i < 11; i++) {
            int id = i + 1;
            String firstName =  "Имя" + (i + 1);
            String lastName = "Фамилия" + (i + 1);
            String middleName = "Отчество" + (i +1);
            int department = (i % 5 ) + 1;
            double salary = 50 + (Math.random() * 400) ;
            Employee newEmployee = new Employee(firstName,lastName,middleName,department,salary, id);

            boolean added = employeeBook.addEmployee(newEmployee);
            System.out.println("Добавление " + newEmployee.getFullName() + ":" + (added ? "успешно": "нет свободных мест") );


        }


    }
}