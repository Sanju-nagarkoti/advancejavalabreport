class EmployeeDetails{
    private String name;
    private int age,salary;
    public String getname(){
        return name;
    }
    public void setname(String name){
        this.name =name;
    }
    public int getage(){
        return age;
    }
    public void setage(int age){
        this.age=age;
    }
     public int getsalary(){
        return salary;
    }
    public void setsalary(int salary){
        this.salary=salary;
    }
}
public class Employee {
    public static void main(String[] args) {
        EmployeeDetails emp=new EmployeeDetails();
        emp.setname("Ram");
        emp.setage(20);
        emp.setsalary(2000);
        System.out.println("Name:"+emp.getname());
        System.out.println("Age"+emp.getage());
        System.out.println("Salary:"+emp.getsalary());
        
    }
    
}
