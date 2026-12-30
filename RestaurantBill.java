import java.util.Scanner;
public class RestaurantBill {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Restaurant Name: ");
        String name = input.nextLine();
        System.out.print("Enter Total Bill Amount: ");
        double bill = input.nextDouble();
        System.out.print("Enter Tip Percentage: ");
        float tipPercentage = input.nextFloat();
        System.out.print("Enter Number of People: ");
        int people = input.nextInt();
        double tip = bill * tipPercentage / 100;
        double totalBill = bill + tip;
        double eachPerson = totalBill / people;
        System.out.println("\n----- BILL RECEIPT -----");
        System.out.println("Restaurant Name: " + name);
        System.out.println("Bill Amount: " + bill);
        System.out.println("Tip Amount: " + tip);
        System.out.println("Total Bill: " + totalBill);
        System.out.println("Number of People: " + people);
        System.out.println("Each Person Should Pay: " + eachPerson);
        input.close();
    }
}