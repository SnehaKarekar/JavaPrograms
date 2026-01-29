import java.util.ArrayList;

public class DuplicateElementsInArray {
	
	public void maxAndMin(int[] arr) {
		ArrayList<Integer> al =  new ArrayList<Integer>();
		for(int i = 0; i < arr.length; i++) {
			int element = arr[i];
			int index = i;
			int count = 0;
			for(int j = 0; j < arr.length; j++) {
				if((index != j) && (element == arr[j])) {
					count = count + 1;
				}
			}
			
			if(count >= 1 && !al.contains(element)) {
				al.add(element);
			}
		}
		System.out.println("Duplicate elements = "+al);
	}
	
	public static void main(String[] args) {
		DuplicateElementsInArray d = new DuplicateElementsInArray();
		int[] a = {5,1,3,4,1,5};
		d.maxAndMin(a);
	}
}
