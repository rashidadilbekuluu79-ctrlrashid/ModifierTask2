public class Main {
    public static void main(String[] args) {
        Employee employee = new Employee(80000);
        Manager manager = new Manager();
        System.out.println("Заплата сотрудника: ");
        System.out.println(employee.getSalary());

        manager.increaseSalary(employee,20000);
        System.out.println("Менеджер повисел зарплату теперь у сотрудника столько зарплаты: ");
        System.out.println(manager.getSalary(employee));

    }
}