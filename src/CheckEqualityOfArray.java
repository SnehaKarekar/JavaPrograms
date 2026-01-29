
public class CheckEqualityOfArray {

	static int count = 0;
	
	public static void checkEqualityOfArray(int[] a1, int[] a2) {
		if((a1.length != a2.length) || a1.length == 0 || a2.length == 0) {
			System.out.println("Both arrays are NOT equal");
		}
		else if(a1.length == a2.length) {
			for(int i = 0; i < a1.length; i++) {
				if(a1[i] == a2[i])
				{
					count = count + 1;
				}
			}
			if(count == a1.length) {
				System.out.println("Both arrays ARE equal");
			}
			else {
				System.out.println("Both arrays are NOT equal");
			}
		}
		else {
			System.out.println("Invalid data");
		}
	}
	
	public static void main(String[] args) {
		int[] arr1 = {1,2,3,4,5};
		int[] arr2 = {1,2,3,4};
		checkEqualityOfArray(arr1,arr2);
	}
}
