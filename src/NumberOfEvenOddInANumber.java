
public class NumberOfEvenOddInANumber {

	public static void main(String[] args) {
		int num = 1234591;
		int numOfEven = 0;
		int numOfOdd = 0;
		
		while(num > 0) {
			int remainder = num%10;
			
			if(remainder%2 == 0) {
				numOfEven = numOfEven + 1;
			}
			else {
				numOfOdd = numOfOdd + 1;
			}
			num = num/10;
		}
		System.out.println("Number Of Even Numbers = "+numOfEven);
		System.out.println("Number Of Odd Numbers = "+numOfOdd);
	}
}
