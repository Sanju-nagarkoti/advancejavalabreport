class Person{
    private String firstname;
    private String lastname;
    private int age;
    public Person(String firstname, String lastname, int age){
        this.firstname=firstname;
        this.lastname=lastname;
        this.age=age;
    }
    public void showInfo(){
        System.out.println("Name:"+firstname+" "+lastname);
        System.out.println("Age:"+ age);
    }
}
class Student extends Person{
    private String faculty;
    public Student(String firstname,String lastname,int age,String faculty){
        super(firstname,lastname,age);
        this.faculty=faculty;
    }
    
}
class Teacher extends Person{
    private double salary;
    public Teacher(String firstname,String lastname,int age, double salary){
       super(firstname,lastname,age);
       this.salary=salary;
    }
    public void showInfo(){
        super.showInfo();
        System.out.println("Salary:"+salary);
    }
}
public class PersonDemo {
    public static void main(String[] args) {
        Student std=new Student("Sita","Shrestha",19,"BCA");
        System.out.println("Student Details");
        std.showInfo();
        System.out.println();
        Teacher tr=new Teacher("Ramesh","Pradhan",27,3000);
        System.out.println("Teacher Details");
        tr.showInfo();
    }
}
