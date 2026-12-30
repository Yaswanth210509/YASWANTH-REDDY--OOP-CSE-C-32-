import java.util.Scanner;
public class StudentReport {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Roll Number: ");
        int rollNo = input.nextInt();
        input.nextLine();
        System.out.print("Enter Full Name: ");
        String name = input.nextLine();
        System.out.print("Enter Maths Marks: ");
        int maths = input.nextInt();
        System.out.print("Enter Physics Marks: ");
        int physics = input.nextInt();
        System.out.print("Enter Java Marks: ");
        int java = input.nextInt();
        int total = maths + physics + java;
        double percentage = (total / 300.0) * 100;
        System.out.println("\n----- STUDENT REPORT CARD -----");
        System.out.println("Roll Number: " + rollNo);
        System.out.println("Student Name: " + name);
        System.out.println("Maths Marks: " + maths);
        System.out.println("Physics Marks: " + physics);
        System.out.println("Java Marks: " + java);
        System.out.println("Total Marks: " + total + "/300");
        System.out.println("Percentage: " + percentage + "%");
        if (maths >= 40 && physics >= 40 && java >= 40) {
            System.out.println("Result: PASS");
        } else {
            System.out.println("Result: FAIL");
        }
    input.close();
    }
}