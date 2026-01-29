
public class LargestOf3Numbers {

	public static void main(String[] args) {
		int a = 3, b = 5, c = 1;
		
		if(a>b && a>c) {
			System.out.println("Largest of "+a+","+b+","+c+" = "+a);
		}
		else if(b>a && b>c) {
			System.out.println("Largest of "+a+","+b+","+c+" = "+b);
		}
		else {
			System.out.println("Largest of "+a+","+b+","+c+" = "+c);
		}
	}
}