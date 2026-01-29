public class PrimeNumber {
	public static void primeNum(int num){
		int count = 1, inc = 0;
		
		while(count<=num)
		{
			if(num%count == 0) {
				inc = inc + 1;
			}
			count++;
		}
		
		if(inc > 2)
			System.out.println(num+" is not a prime number");
		else
			System.out.println(num+" is a prime number");
	}
	
	public static void main(String[] args) {
		primeNum(3);
	}
}
