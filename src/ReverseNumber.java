
public class ReverseNumber {

	public static void main(String[] args) {
		int num = 159;
		int temp = num;
		int sum = 0;
		while(num > 0) {
			int remainder = num%10;
			sum = (sum*10) + remainder;
			num = num/10;
		}
		System.out.println("reverse of "+temp+" is : "+sum);
	}
}
