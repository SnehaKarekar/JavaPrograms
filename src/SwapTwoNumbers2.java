public class SwapTwoNumbers2 {
	public static void main(String[] args) {
		int a = 5, b = 8;
		a = a+b;		//	5+8	=	13
		b = a-b;		//	13-5	=	8
		a = a-b;		//13-8	=	5
		System.out.println("a = "+a);
		System.out.println("b = "+b);
	}
}
