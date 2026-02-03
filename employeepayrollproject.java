import java.util.ArrayList;
import java.util.List;

abstract class Employee{
    private String name;
    private int id;

public Employee(String name, int id){
    this.name=name;
    this.id=id;
}
public String getName(){
    return name;
}
public int getId(){
    return id;
}
public abstract double calculatesalary();

public String toString(){
return "Employee[name="+name+", id="+id+" , salary="+calculatesalary()+"]";
}
}
 class Fulltimeemployee extends Employee {
private double monthlysalary;
 
    public Fulltimeemployee(String name, int id, double monthlysalary){
    super(name, id);
    this.monthlysalary=monthlysalary;
    }
    public double calculatesalary(){
        return monthlysalary;
    }

}
  class Parttimeemployee extends Employee {
   private int hoursworked;
   private double hourlyrate;
   public Parttimeemployee(String name, int id,int hoursworked,double hourlyrate){
      super(name, id);
      this.hourlyrate=hourlyrate;
      this.hoursworked=hoursworked;

   }
    public double calculatesalary(){
        return hourlyrate*hoursworked;
    }
   }
   class Payrollsystem {
   private ArrayList<Employee> employeeList;
   public Payrollsystem(){
    employeeList=new ArrayList<>();
   }
    public void addEmployee(Employee employee){
        employeeList.add(employee);
    }
    public void removeEmployee(int id){
        Employee employeetoremove=null;
        for (Employee employee:employeeList){
            if(employee.getId()==id){
                employeetoremove=employee;
                break;
            }
        }
       if(employeetoremove != null){
        employeeList.remove(employeetoremove);
       }                           
    }
    public void displayEmployees(){
        for(Employee employee: employeeList){
            System.out.println(employee);
        }

    }
   }
public class employeepayrollproject{
    public static void main(String[] args) {
        Payrollsystem payrollsystem= new Payrollsystem();
        Fulltimeemployee emp1 = new Fulltimeemployee("vikas", 1,70000.0); 
        Parttimeemployee emp2 = new Parttimeemployee("lala", 02, 40, 100);
        payrollsystem.addEmployee(emp1);
        payrollsystem.addEmployee(emp2);
        System.out.println("initial employee details: ");
        payrollsystem.displayEmployees();
        System.out.println("removing employee");
        payrollsystem.removeEmployee(2);
        System.out.println("remaining employee details");
        payrollsystem.displayEmployees();
    }
}