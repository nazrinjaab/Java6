//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {

    Student.schoolName="12 sayli";

    Student student = new Student("Nazrin");
    Student student1 = new Student("Nermin");
    Student student2 = new Student("Ahmed");

    System.out.println(student.name+" "+Student.schoolName);
    System.out.println(student1.name+" "+Student.schoolName);
    System.out.println(student2.name+" "+Student.schoolName); //1

    System.out.println("---------------------------------------------");

    System.out.println(Calculator.addVariables(1,2));
    System.out.println(Calculator.subtractVariables(1,2));
    System.out.println(Calculator.multiplyVariables(1,3)); //2


    System.out.println("---------------------------------------------");

    Employee employee = new Employee("Nazrin");
    Employee employee1 = new Employee("Ahmed");
    Employee employee2 = new Employee("Yunis");
    Employee employee3 = new Employee("Aise");
    Employee employee4 = new Employee("Gunes");

    System.out.println(Employee.employeeCount); //3

    System.out.println("---------------------------------------------");



    Dog dog = new Dog();
    dog.makeSound();
    Cat cat = new Cat();
    cat.makeSound(); //4

    System.out.println("---------------------------------------------");


    MusicPlayer musicPlayer = new MusicPlayer();
    musicPlayer.canDownload();
    musicPlayer.canPlay();  //5

    System.out.println("---------------------------------------------");


    Circle circle = new Circle(2);
    System.out.println(circle.calculateArea());
    Rectangle rectangle = new Rectangle(2,3);
    System.out.println(rectangle.calculateArea());

}
