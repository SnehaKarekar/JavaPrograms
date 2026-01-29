import java.util.ArrayList;

public class FindMissingNumInArray {
	static ArrayList<Integer> al1 = new ArrayList<Integer>();
	static ArrayList<Integer> al2 = new ArrayList<Integer>();
	public static void missingNum(int[] a) {
		for(int i = 0; i < a.length-1; i++) {
			int temp = 0;
			for(int j = i+1; j < a.length; j++) {
				if(a[j] < a[i]) {
					temp = a[i];
					a[i] = a[j];
					a[j] = temp;
				}
			}
		}

		int min = a[0];
		int max = a[a.length-1];
		
		for(int i = 0; i< a.length; i++) {
			al1.add(a[i]);
		}
		for(int j = min; j<= max; j++) {
			if(!al1.contains(j))
			{
				al2.add(j);
			}
		}
		System.out.println(al2);
	}
	
	public static void main(String[] args) {
		int[] a = { 5, 2, 4, 1,9};
		missingNum(a);
	}
}