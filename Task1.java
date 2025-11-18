import java.util.Scanner;
public class Task1{
	public static void main(String [] args){

	Scanner input = new Scanner (System.in);
	
	int comp_choice = (int)((Math.random() )* 3);

	System.out.print("Enter your choice  0 for scissor , 1 for rock , 2 for paper = ");
	int choice = input.nextInt();

	System.out.println("Your Choice : " + choice);
	System.out.println("Computer Choice " + comp_choice);

	{
	if (choice == comp_choice)
	System.out.println("Its a Draw");

	else if (((choice ==  0 ) && (comp_choice == 2) ) || ((choice == 1) && (comp_choice == 0)) || ((choice ==2) && (comp_choice ==1)))
	System.out.println("You Win");

	else
	System.out.print("Computers Wins");

	}
	System.out.println("The End");

	}
}








