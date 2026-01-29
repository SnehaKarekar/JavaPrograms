
public class SumOfDigitsInANumber {

	public static void main(String[] args) {
		int num = 1234591;
		int temp = num;
		int sum = 0;
		while(num > 0) {
			int remainder = num%10;
			sum = sum + remainder;
			num = num/10;
		}	
		System.out.println("sum of "+temp+" is "+sum);
	}
}