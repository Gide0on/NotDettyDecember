public class ArrayDinner {

    public static int findSecondLargest(int[] numbers) {

        int largestNumber = numbers[0];
        int secondLargestNumber = numbers[0];

        for (int currentNumber : numbers) {

            if (currentNumber > largestNumber) {

                secondLargestNumber = largestNumber;
                largestNumber = currentNumber;

            } else if (currentNumber > secondLargestNumber &&
                       currentNumber < largestNumber) {

                secondLargestNumber = currentNumber;
            }
        }

        return secondLargestNumber;
    }

    public static void main(String[] args) {

        int[] numbers = {10, 25, 8, 40, 15, 30};

        int result = findSecondLargest(numbers);

        System.out.println("Second largest element is: " + result);
    }
}
