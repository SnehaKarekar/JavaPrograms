/*
 153: 13 + 53 + 33 = 1 + 125+ 27 = 153 
 1634: 14 + 64 + 34 + 44 = 1 + 1296 + 81 + 256 = 1643
 */
public class ArmstrongNumber {
	static int num = 8208, count = 0, sum = 0, temp=num, temp1=num;
	public static void findArmstrongNumber(){
		while(num > 0) {
			count = count + 1;
			num = num/10;
		}
		while(temp > 0) {
			int mul = 1;
			int digit = temp%10;
			for(int i=1; i<=count; i++) {
				mul = mul * digit;
			}

			temp = temp/10;
			sum = sum + mul;
		}
		if(sum == temp1)
			System.out.println(temp1+" is a armstrong number");
		else
			System.out.println(temp1+" is not a armstrong number");
	}
	public static void main(String[] args) {
		findArmstrongNumber();
	}

}
