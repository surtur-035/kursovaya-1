public class Main {
    public static void main(String[] args) {

        EmployeeBook employeeBook = new EmployeeBook();

        System.out.println("== Добавление сотрудников ==");
        for (int i = 1; i <= 11; i++) {
            String fullName = "ИМЯ " + i;
            int department = (i % 5) + 1;
            int salary = 50 + (i * 35);

            Employee employee = new Employee(fullName, department, salary);
            boolean added = employeeBook.addEmployee(employee);
            System.out.println("Сотрудник " + fullName + " добавлен: " + added);
        }

        System.out.println("Всего сотрудников в книге: " + employeeBook.getSize());

        System.out.println();
        employeeBook.printAllEmployees();

        System.out.println();
        System.out.println("== Средняя зарплата ==");
        System.out.printf("Средняя зарплата: %.2f", employeeBook.calculateAverageSalary());
        System.out.println();

        System.out.println();
        employeeBook.calculateTaxes("PROPORTIONAL");
        System.out.println();
        employeeBook.calculateTaxes("PROGRESSIVE");

        System.out.println();
        employeeBook.indexDepartmentSalaries(3, 10.0);

        System.out.println();
        employeeBook.findFirstEmployeeInDepartmentWithSalary(2, 200);

        System.out.println();
        employeeBook.findEmployeesWithSalaryLessThan(250, 3);

        Employee testEmployee = new Employee("Тестовый", 1, 150);
        boolean contains = employeeBook.containsEmployeeBySalary(testEmployee);
        System.out.println();
        System.out.println("== Проверка наличия сотрудника с зарплатой 150 ==");
        System.out.println("Сотрудник с зарплатой 150 найден: " + contains);

        System.out.println();
        System.out.println("== Поиск сотрудника по ID ==");
        Employee foundEmployee = employeeBook.getEmployeeById(3);
        if (foundEmployee != null) {
            System.out.print("Найден сотрудник: ");
            foundEmployee.printShortInfo();
        } else {
            System.out.println("Сотрудник с ID 3 не найден");
        }

        System.out.println();
        System.out.println("== Тестирование edge cases ==");

        Employee nonExistent = employeeBook.getEmployeeById(999);
        System.out.println("Поиск несуществующего ID: " + (nonExistent == null ? "не найден" : "ошибка"));

        EmployeeBook emptyBook = new EmployeeBook();
        System.out.println("Средняя зарплата в пустой книге: " + emptyBook.calculateAverageSalary());
        System.out.println();

        emptyBook.findEmployeesWithSalaryLessThan(1000, 5);
    }
}