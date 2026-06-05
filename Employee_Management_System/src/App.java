public class App {
    public static void main(String[] args) throws Exception {
        
        Employee emp1 = new Employee(10, "Jack Fraser", "Admin Assistant", 30000);
        emp1.RaiseSalary(10);
        emp1.PrintEmployeeDetails();

        Employee emp2 = new Employee(20, "John Kallis", "Software Engineer", 60000);
        emp2.RaiseSalary(15);
        emp2.PrintEmployeeDetails();
    }
}
