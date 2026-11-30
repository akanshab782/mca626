import java.util.Scanner;
class Employee{
    String name;
    int EmpId;
    String dept;

    Employee(String name , int EmpId, String dept){
        this.name=name;
        this.EmpId=EmpId;
        this.dept=dept;

    }
    public double calcsal(){
        return 0.0;
    }
    void display(){
        System.out.println("Employee name:"+name);
        System.out.println("Employee Id:"+EmpId);
        System.out.println("Employee department :"+dept);
        System.out.println("Salary"+calcsal());
    }
}
class Fullemp extends Employee{
    double bs,bonus;
    Fullemp(String name, int EmpId, String dept,double bs,double bonus){
        super(name,EmpId,dept);
        this.bs=bs;
        this.bonus=bonus;
    }
    public double calcsal(){
        return bs+bonus;
    }
}
class Partemp extends Employee{
     double hoursworked, hourlyrate;
    Partemp(String name, int EmpId, String dept,double hoursworked,double hourlyrate){
        super(name,EmpId,dept);
         this.hoursworked = hoursworked;
        this.hourlyrate = hourlyrate;
    }
    public double calcsal(){
          return hoursworked * hourlyrate;
    }

}
public class Main2{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Full-time Employee");
        System.out.println("2. Part-time Employee");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        Employee e;

        System.out.print("Enter Employee Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Employee ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        if (choice == 1) {

            System.out.print("Enter Base Salary: ");
            double bs = sc.nextDouble();

            System.out.print("Enter Bonus: ");
            double bonus = sc.nextDouble();

            e = new Fullemp(name, id, dept, bs, bonus);

        } else if (choice == 2) {

            System.out.print("Enter Hours Worked: ");
            double hours = sc.nextDouble();

            System.out.print("Enter Hourly Rate: ");
            double rate = sc.nextDouble();
            e = new Partemp(name, id, dept, hours, rate);

        } else {
            System.out.println("Invalid Choice!");
            sc.close();
            return;
        }

        System.out.println("\n----- Employee Details -----");
        e.display();

        sc.close();
    }
}
