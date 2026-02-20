import java.util.Scanner;

class employee {

    protected int empid;
    private String ename;
    protected double basic;

    public employee(int id, String name, double basicSalary) {
        empid = id;
        ename = name;
        basic = basicSalary;
    }

    public double earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        return basic + da + hra;
    }
}

class sales extends employee {

    public sales(int id, String name, double basicSalary) {
        super(id, name, basicSalary);
    }

    public double tallowance() {
        return 0.05 * earnings();
    }
}

public class CODES1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the employee id and employee name");
        int id = sc.nextInt();
        String name = sc.next();

        System.out.println("Enter the basic salary");
        double basic = sc.nextDouble();

        sales obj = new sales(id, name, basic);

        double totalEarning = obj.earnings();   // As per given output

        System.out.println("The emp id of the employee is " + obj.empid);
        System.out.println("The total earning is " + totalEarning);

        sc.close();
    }
}