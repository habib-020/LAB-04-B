import java.util.Scanner;
public class Task3{
	public static void main(String[] args){

	Scanner input = new Scanner (System.in);

	System.out.print("Enter a number");
	int numb = input.nextInt();

	if (numb > 0){
	System.out.println("Number is Positive");
	
		if(numb %2 == 0)
		System.out.println("It is a even number ");
		else
		System.out.println("it is an odd number "); }

	else if (numb < 0 )
	System.out.println("Number is Negative ");

	else
	System.out.print("Number is zero");

	}
}







