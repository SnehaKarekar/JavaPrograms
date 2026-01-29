public class SumOfElementsInAnArray {
	static int sum = 0;
	
	public static int sumOfElements(int[] arr) {
		for(int i = 0; i < arr.length; i++) {
			sum = sum + arr[i];
		}
		return sum;
	}
	
	public static void main(String[] args) {
		int[] a = {1,2,3,4,5,6};
		System.out.println("sum of Elements in an array is = "+sumOfElements(a));
	}
}