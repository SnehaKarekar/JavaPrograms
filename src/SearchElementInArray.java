import java.util.ArrayList;

public class SearchElementInArray {
	public void searchElement(int[] arr, int find) {
		ArrayList<Integer> al =  new ArrayList<Integer>();
		
		for(int i = 0; i < arr.length; i++) {
			if(find == arr[i]) {
				al.add(i);
			}
		}
		if(al.size() > 0)
			System.out.println(find +" is present in array at position "+al);
		else
			System.out.println(find +" is not present in array");
	}
	
	public static void main(String[] args) {
		SearchElementInArray s = new SearchElementInArray();
		int[] a = {5,1,3,4,1,5};
		s.searchElement(a, 5);
		s.searchElement(a, 0);
	}
}