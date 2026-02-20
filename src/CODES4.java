import java.util.Scanner;

interface Employee {
    void getDetails();
}

interface ManagerDetails extends Employee {
    void getDeptDetails();
}

class Head implements ManagerDetails {

    int empId;
    String empName;
    String deptId;
    String deptName;

    Scanner sc = new Scanner(System.in);

    public void getDetails() {
        System.out.print("Enter employee id - ");
        empId = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter employee name - ");
        empName = sc.nextLine();
    }

    public void getDeptDetails() {
        System.out.print("Enter department id - ");
        deptId = sc.nextLine();

        System.out.print("Enter department name - ");
        deptName = sc.nextLine();
    }

    void display() {
        System.out.println("Employee id - " + empId);
        System.out.println("Employee name - " + empName);
        System.out.println("Department id - " + deptId);
        System.out.println("Department name - " + deptName);
    }
}

public class CODES4 {
    public static void main(String[] args) {

        Head obj = new Head();

        obj.getDetails();
        obj.getDeptDetails();
        obj.display();
    }
}