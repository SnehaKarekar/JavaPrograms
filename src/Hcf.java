
public class Hcf {

	public static void main(String[] args) {
		int num1 = 24;	//2*3*2*2
		int num2 = 36;	//2*3*2*3
		//hcf = 2*3*2=12
		int hcf = 0;
		for(int i =1; i<=num1 || i<=num2; i++) {
			if(num1%i==0 && num2%i==0) {
				hcf = i;
			}
		}
		System.out.println(hcf);

	}

}
