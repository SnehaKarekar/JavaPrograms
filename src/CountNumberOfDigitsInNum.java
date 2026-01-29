
public class CountNumberOfDigitsInNum {

	public static void main(String[] args) {
		int num = 12345;
		int temp = num;
		int count = 0;
		while(num > 0)
		{
			int r = num % 10;
			if(r != 0)
			{
				count = count + 1;
			}
			num = num/10;
		}
		System.out.println("Number of digits in "+temp+" = "+count);
	}
}
