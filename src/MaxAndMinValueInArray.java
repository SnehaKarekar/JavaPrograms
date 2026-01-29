
public class MaxAndMinValueInArray {
	public void maxAndMin(int[] arr) {
		int length = arr.length;
		for(int i = 0; i < arr.length-1; i++) {
			for(int j = i+1; j < arr.length; j++) {
				int temp = 0;
				if(arr[j] < arr[i]) {
					temp = arr[j];
					arr[j] = arr[i];
					arr[i] = temp;
				}
			}
		}
		System.out.println("Maximum value = "+arr[0]);
		System.out.println("Minimum value = "+arr[length-1]);
	}
	
	public static void main(String[] args) {
		MaxAndMinValueInArray m = new MaxAndMinValueInArray();
		int[] a = {5,1,3,4};
		m.maxAndMin(a);
	}
}
