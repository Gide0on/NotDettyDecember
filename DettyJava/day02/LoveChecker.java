import java.util.Scanner;

public class LoveChecker {
    public static boolean loveverification(int flower1, int flower2) {
         return (flower1 %2==0 && flower2 %2 !=0) || (flower2 %2==0 && flower1 %2 !=0);
    }

    public static void main(String[] args) {
        Scanner type = new Scanner(System.in);

        System.out.print("Enter petals for Timmy's flower: ");
        int flower1 = type.nextInt();

        System.out.print("Enter petals for Sarah's flower: ");
        int flower2 = type.nextInt();

        if (loveverification(flower1, flower2)) {
            System.out.println("true - They are in love!");
        } else {
            System.out.println("false - They are NOT in love!");
        }

    }
}
