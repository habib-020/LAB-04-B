import java.util.Scanner;
public class Task4{
	public static void main(String [] args ){

	Scanner input = new Scanner(System.in);

	System.out.print("Enter Years of Service : ");
	int service = input.nextInt();

	if (service < 3)
	System.out.print("You are not Eligible ");
	else
		System.out.print("Enter performance rating from 1-3");
		int perf = input.nextInt();
		if (perf == 3)
		System.out.print("Congrats You Got a Bonus of 10,000 $ ");
			else if (perf==2) 
			System.out.print("Congrats You Got a Bonus of 5000 $ ");
			else if (perf== 1)
			System.out.print("Congrats You Got a Bonus of 2000 $ ");
			else
			System.out.print("You Entered wrong rating  ");

	}
}






