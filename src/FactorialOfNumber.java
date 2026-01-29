
public class FactorialOfNumber {

	public static void factorial(int num) {
		int factorial = 1;
		for(int i = num; i >= 1; i--) {
			factorial = factorial*i;
		}
		System.out.println("Factorial of "+num+" is "+factorial);
	}
	public static void main(String[] args) {
		factorial(12);
	}

}
