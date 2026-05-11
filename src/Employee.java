public class Employee {

    String name;
    static int employeeCount=0;


    public Employee(String name){
        this.name=name;
        employeeCount++;
    }
}
