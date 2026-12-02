//Write an application that reads numbers between 1 and 15 from the user. The program should stop collecting unputs only when user enters 22. Afret collecting inputs, the program should display the same number of adjacent asterisks. For example, if your program reads the number "3", it should display ***. Display the bars of asterisks after you have collected all the inputs from the user.
//
import java.util.Scanner;
public class Day01_Lunch{
	public static void main(String[] args){
Scanner type = new Scanner(System.in);


        int number = 0;
        String space = "";

        while (true) {
            System.out.print("Enter a number from [1-15], '22 to end program': ");
            number = type.nextInt();

            if (number == 22) {
                break;
            }
            if (number < 1 || number > 15) {
    					System.out.println("INVALID NUMBER!!!");
            }

            if (number >=1 && number <=15) {
                for (int counter = 0; counter < number; counter++) {
                    space += "*";
                }
                space += "\n";
    
            }
           
        }

        System.out.print(space);


	}
}
