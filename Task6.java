import java.util.Scanner;
public class Task6 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double price;
        double discount_price;

        System.out.print("Enter Number of Packages of Retail : ");
        int pack = input.nextInt();

        if (pack > 10 && pack < 20) {
            price = pack * 99;
            discount_price = price - (price * 0.2);
            System.out.println("Discount = 20%");
            System.out.println("Total Amount before discount = " + price);
            System.out.println("Total Amount after discount = " + discount_price);
        } 
        else if (pack > 20 && pack < 50) {
            price = pack * 99;
            discount_price = price - (price * 0.3);
            System.out.println("Discount = 30%");
            System.out.println("Total Amount before discount = " + price);
            System.out.println("Total Amount after discount = " + discount_price);
        } 
        else if (pack > 50 && pack < 100) {
            price = pack * 99;
            discount_price = price - (price * 0.4);
            System.out.println("Discount = 40%");
            System.out.println("Total Amount before discount = " + price);
            System.out.println("Total Amount after discount = " + discount_price);
        } 
        else if (pack > 100) {
            price = pack * 99;
            discount_price = price - (price * 0.5);
            System.out.println("Discount = 50%");
            System.out.println("Total Amount before discount = " + price);
            System.out.println("Total Amount after discount = " + discount_price);
        } 
        else {
            System.out.println("Sorry! Enter a quantity greater than 10");
        }
    }
}
