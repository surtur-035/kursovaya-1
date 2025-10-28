public class EmployeeBook {
    private final Employee[] employees;
    private int size;

    public EmployeeBook() {
        this.employees = new Employee[10];
        this.size = 0;
    }

    public void printAllEmployees() {
        System.out.println("== Список всех сотрудников ==");
        for (Employee employee : employees) {
            if (employee != null) {
                System.out.println(employee.toString());
            }
        }
    }

    public double calculateAverageSalary() {
        if (size == 0) {
            return 0.0;
        }

        int totalSalary = 0;
        int count = 0;

        for (Employee employee : employees) {
            if (employee != null) {
                totalSalary += employee.getSalary();
                count++;
            }
        }

        return (double) totalSalary / count;
    }

    public void calculateTaxes(String taxType) {
        System.out.println("== Расчет налогов (" + taxType + ") ==");

        for (Employee employee : employees) {
            if (employee != null) {
                double tax = calculateTaxForEmployee(employee, taxType);
                System.out.println("Сотрудник " + employee.getFullName() +
                        ", Зарплата: " + employee.getSalary() +
                        ", Налог: " + String.format("%.2f", tax));
            }
        }
    }

    private double calculateTaxForEmployee(Employee employee, String taxType) {
        int salary = employee.getSalary();

        switch (taxType.toUpperCase()) {
            case "PROPORTIONAL":
                return salary * 0.13;

            case "PROGRESSIVE":
                if (salary <= 150) {
                    return salary * 0.13;
                } else if (salary <= 350) {
                    return salary * 0.17;
                } else {
                    return salary * 0.21;
                }

            default:
                System.out.println("Неизвестный тип налога: " + taxType);
                return 0.0;
        }
    }

    public void indexDepartmentSalaries(int department, double percentage) {
        System.out.println("== Индексация зарплат отдела " + department + " на " + percentage + "% ==");

        for (Employee employee : employees) {
            if (employee != null) {
                if (employee.getDepartment() == department) {
                    int oldSalary = employee.getSalary();
                    int newSalary = (int) (oldSalary * (1 + percentage / 100));
                    employee.setSalary(newSalary);
                    System.out.println("Сотрудник " + employee.getFullName() +
                            ": " + oldSalary + " -> " + newSalary);
                } else {
                    continue;
                }
            }
        }
    }

    public void findFirstEmployeeInDepartmentWithSalary(int department, int minSalary) {
        System.out.println("== Поиск сотрудника отдела " + department + " с зарплатой > " + minSalary + " ==");

        for (int i = 0; i < employees.length; i++) {
            Employee employee = employees[i];
            if (employee != null && employee.getDepartment() == department && employee.getSalary() > minSalary) {
                System.out.print("Найден сотрудник: ");
                employee.printShortInfo();
                break;
            }
        }
    }

    public void findEmployeesWithSalaryLessThan(int wage, int employeeNumber) {
        System.out.println("== Поиск первых " + employeeNumber + " сотрудников с зарплатой < " + wage + " ==");

        int count = 0;
        int index = 0;

        while (index < employees.length && count < employeeNumber) {
            Employee employee = employees[index];
            if (employee != null && employee.getSalary() < wage) {
                employee.printShortInfo();
                count++;
            }
            index++;

            if (count == employeeNumber) {
                break;
            }
        }

        if (count == 0) {
            System.out.println("Сотрудники с зарплатой меньше " + wage + " не найдены.");
        }
    }

    public boolean containsEmployeeBySalary(Employee targetEmployee) {
        for (Employee employee : employees) {
            if (employee != null && employee.equals(targetEmployee)) {
                return true;
            }
        }
        return false;
    }

    public boolean addEmployee(Employee employee) {
        for (int i = 0; i < employees.length; i++) {
            if (employees[i] == null) {
                employees[i] = employee;
                size++;
                return true;
            }
        }
        return false;
    }

    public Employee getEmployeeById(int id) {
        for (Employee employee : employees) {
            if (employee != null && employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public int getSize() {
        return size;
    }
}
