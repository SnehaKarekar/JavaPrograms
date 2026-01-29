import java.util.ArrayList;

public class EvenAndOddNumFromArray {

	public static void findEvenAndOdd(int[] arr){
		ArrayList<Integer> even = new ArrayList<Integer>();
		ArrayList<Integer> odd = new ArrayList<Integer>();
		for(int i=1; i<=arr.length; i++) {
			if(i%2 == 0) {
				even.add(i);
			}
			else {
				odd.add(i);
			}
		}
		
		System.out.println("Even numbers "+even);
		System.out.println("Odd numbers "+odd);
	}
	
	public static void main(String[] args) {
		int[] numArr = {1,2,3,4,5};
		findEvenAndOdd(numArr);
	}
}
