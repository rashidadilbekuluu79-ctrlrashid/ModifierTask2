public class Manager extends Employee {

    void increaseSalary(Employee employee, double amount) {
         employee.salary+=amount;
     }

     double getSalary(Employee employee) {
        return employee.salary;
     }

}
