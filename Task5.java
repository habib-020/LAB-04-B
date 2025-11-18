import java.util.Scanner;
public class Task5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        double rate;

        System.out.print("Enter weight of Package in pounds : ");
        int weight = input.nextInt();

        if (weight < 2) {
            rate = weight * 1.10;
            System.out.print("Rate = " + rate);
        } 
        else if (weight > 2 && weight < 6) {
            rate = weight * 2.20;
            System.out.print("Rate = " + rate);
        } 
        else if (weight > 6 && weight < 100) {
            rate = weight * 3.70;
            System.out.print("Rate = " + rate);
        } 
        else {
            rate = weight * 3.80;
            System.out.print("Rate = " + rate);
        }
    }
}

