import java.util.Scanner;

public class BackToSender {

  
    public static int calculateWage(int deliveries) {

        int amountPerParcel;
        int basePay = 5000;

        
        if (deliveries < 50) {
            amountPerParcel = 160;
        }
        else if (deliveries >= 50 && deliveries <= 59) {
            amountPerParcel = 200;
        }
        else if (deliveries >= 60 && deliveries <= 69) {
            amountPerParcel = 250;
        }
        else {
            amountPerParcel = 500;
        }

        
        int wage = (deliveries * amountPerParcel) + basePay;

        return wage;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of successful deliveries: ");
        int deliveries = input.nextInt();

        
        if (deliveries < 0 || deliveries > 100) {
            System.out.println("Invalid number of deliveries. Enter between 0 and 100.");
        }
        else {
            
            int result = calculateWage(deliveries);

            System.out.println("Rider's total wage is: N" + result);
        }

    }
}
