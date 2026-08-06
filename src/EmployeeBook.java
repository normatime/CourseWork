public class EmployeeBook {
    private Employee[] employees = new Employee[10];

    public void printEmployees() {
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee);
            }


        }
    }

    public int calculateSalary() {
        int sum = 0;
        int employeeCount = 0;
        for (Employee employee : employees) {
            if (employee == null) {
                break;
            }
            sum += employee.getSalary();
            employeeCount++;

        }
        return sum / employeeCount;


    }

    public double conclusionTaxProportional(double salary, String taxType) {

        switch (taxType) {
            case "PROPORTIONAL":
                return salary * 0.13;

            case "PROGRESSIVE":
                if (salary < 150) {
                    return salary * 0.13;
                } else if (salary < 350) {
                    return salary * 0.17;
                } else {
                    return salary * 0.21;
                }
            default:
                throw new IllegalArgumentException("Неверный тип рассчёта");
        }


    }

    public void indexSalary(int department, double percent) {

        for (Employee employee : this.employees) {
            if (employee == null || employee.getDepartment() != department) {
                continue;
            }
            double newSalary = employee.getSalary() * (1 + percent / 100);
            employee.setSalary(newSalary);
        }


    }

    public void searchSalary(int department, double salary) {
        for (Employee employee : this.employees) {
            if (employee != null && employee.getDepartment() == department && employee.getSalary() > salary) {
                employee.printShortInfo();
                break;
            }


        }
    }

    public void getEmployeesWithSalaryLessThanWage(double wage, int employeeNumber) {

        int count = 0;
        int i = 0;
        while (i < employees.length && count < employeeNumber) {
            if (employees[i] != null) {
                if (employees[i].getSalary() < wage) {
                    employees[i].printShortInfo();
                    count++;
                }
            }
            i++;
        }
    }

    public boolean getEmployeeBySalary(Employee employee) {

        for (Employee emp : employees) {
            if (emp != null) {
                if (emp.equals(employee)) {
                    return true;
                }
            }
        }
        return false;

    }

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee emp : employees) {
            if (emp != null && emp.getId() == id) {
                return emp;
            }
        }
        return null;
    }
}





