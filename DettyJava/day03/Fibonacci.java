public class Fibonacci{
	public static void main(String[] args){
	
	int number1 = 0;
	int number2 = 1;	
	while (number1 <=100){
		System.out.println(number1);
		int nextNumber = number1 + number2;
		number1 = number2;
		number2 = nextNumber;
	}
	
	}

}
