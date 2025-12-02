package Activity_Main;
import Activity_Functions.functions;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        functions func = new functions();

        System.out.println("Enter Fullname: ");
        String name = sc.nextLine();

        System.out.println("Enter Address: ");
        String address = sc.nextLine();

        System.out.println("Enter Age: ");
        int age = sc.nextInt();

        System.out.println("Enter Grade: ");
        int grade = sc.nextInt();


        System.out.println("1. Display Full Name");
        System.out.println("2. Display Full Name and Age");
        System.out.println("3. Display Full Name and Address");
        System.out.println("4. Display Full Name and Grade");
        System.out.println("5. Display All Details\n");
        System.out.println("Enter choice: ");
        choice = sc.nextInt();

        if (choice==1) {
            func.fullname(name);

        } else if (choice==2) {
            func.nameAge(name, age);
        }
        else if (choice==3) {
            func.nameAddress(name, address);
        }
        else if (choice==4) {
            func.nameGrade(name, grade);
        }
        else {
            func.allValues(name, age, address, grade);

        }
    }
}


