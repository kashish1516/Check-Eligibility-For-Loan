import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of customers: ");
        int num = scanner.nextInt();
        for (int i = 0; i <= num; i++) {
            System.out.print("Enter the name of customer: ");
            String name = scanner.next();
            System.out.print("Enter the age of customer: ");
            int age = scanner.nextInt();
            System.out.print("Enter the Income of customer: ");
            double income = scanner.nextDouble();
            System.out.print("Enter the civil Score of customer: ");
            int civilScore = scanner.nextInt();
            if (age > 18 && income > 50000 && civilScore > 700) {
                System.out.println(name + " is eligible for loan");
            } else {
                System.out.println(name + " is not eligible for loan");
            }
        }

    }

}
