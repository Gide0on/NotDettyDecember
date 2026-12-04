import java.util.Scanner;

public class PizzaOrder {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);



        System.out.println("\nPizza Type\tSlices\tPrice");
        System.out.println("Sapa Size\t4\t2500");
        System.out.println("Small Money\t6\t2900");
        System.out.println("Big Boys\t8\t4000");
        System.out.println("Odogwu\t\t12\t5200");


        System.out.print("\nEnter number of people: ");
        int people = input.nextInt();



        System.out.print("Enter pizza type: ");
        String pizzaType = input.nextLine();
								
								input.nextLine();


        int slicesPerBox = 0;
        int pricePerBox = 0;

        switch (pizzaType.toLowerCase()) {

            case "sapa size":
                slicesPerBox = 4;
                pricePerBox = 2500;
                break;

            case "small money":
                slicesPerBox = 6;
                pricePerBox = 2900;
                break;

            case "big boys":
                slicesPerBox = 8;
                pricePerBox = 4000;
                break;

            case "odogwu":
                slicesPerBox = 12;
                pricePerBox = 5200;
                break;

            default:
                System.out.println("Invalid pizza type!");
        }


        if (people > 0 && slicesPerBox > 0) {

            int boxes = (people + slicesPerBox - 1) / slicesPerBox;

            int leftoverSlices = (boxes * slicesPerBox) - people;

            int totalPrice = boxes * pricePerBox;


            System.out.println("\n----- ORDER SUMMARY -----");
            System.out.println("Pizza type: " + pizzaType);
            System.out.println("Number of boxes to buy: " + boxes + " boxes");
            System.out.println("Number of leftover slices: " + leftoverSlices);
            System.out.println("Total price: ₦" + totalPrice);

        } else {
            System.out.println("Invalid number of people or pizza type.");
        }
    }
}
