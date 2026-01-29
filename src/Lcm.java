
public class Lcm {

	public static void main(String[] args) {
		int num1 = 16;	//3,6,9,12,15
		int num2 = 24; 	//5,10,15
		int max = (num1>num2)?num1:num2 ;
		int lcm = 0;
		while(true)
		{
			if(max%num1==0 && max%num2==0) {
				System.out.println(max);
				break;
			}
//			max++;
		}
	}
}
