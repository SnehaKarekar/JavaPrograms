
public class PalindromeNumber {

	public static void main(String[] args) {
		int num = 1345, r = 0, newNum = 0;
		int temp = num;
		while(num>0) {
			r = num%10;
			newNum = (newNum*10) + r;
			num = num/10;
		}
		if(temp == newNum) 
			System.out.println(temp +" is a palindrome number");
		else
			System.out.println(temp +" is not a palindrome number");
	}

}
