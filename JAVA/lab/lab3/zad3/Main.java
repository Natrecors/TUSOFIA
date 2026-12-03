package lab.lab3.zad3;


public class Main {
    public static void main(String[] args) {
        Employee[] employees = new Employee[5];
        employees[0] = new Manager("Иван", 3000);
        employees[1] = new Manager("Петър", 3500);
        employees[2] = new Developer("Георги", 2500, 10);
        employees[3] = new Developer("Мария", 2800, 5);
        employees[4] = new Developer("Анна", 2600, 15);

        Employee highestPaid = employees[0];

        for (Employee emp : employees) {
            System.out.printf("Служител: %s, Заплата: %.2f лв.%n", emp.getName(), emp.calculateSalary());
            if (emp.calculateSalary() > highestPaid.calculateSalary()) {
                highestPaid = emp;
            }
        }

        System.out.printf("%nСлужител с най-висока заплата: %s (%.2f лв.)%n", 
            highestPaid.getName(), highestPaid.calculateSalary());
    }
}