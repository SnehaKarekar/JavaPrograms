
public class SortElementsInArray {

	public void sortElements(int[] arr) {
		for(int i = 0; i < arr.length-1; i++) {
			int temp = 0;
			for(int j = 0; j < arr.length; j++) {
				if(arr[j] > arr[i]) {
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
		
		for(int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}
	
	public static void main(String[] args) {
		SortElementsInArray s = new SortElementsInArray();
		int[] a = {5,1,3,4,1,5};
		s.sortElements(a);
	}

}
