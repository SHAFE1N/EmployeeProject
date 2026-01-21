package mainapp;

import java.util.Scanner;
import validation.EmployeeValidation;
import validation.InvalidAgeException;
import validation.InvalidDeptException;

public class MainApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Age: ");
        int age = sc.nextInt();

        System.out.print("Enter Department: ");
        String dept = sc.next();

        try {
            EmployeeValidation.validate(age, dept);
        }
        catch (InvalidAgeException | InvalidDeptException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}
