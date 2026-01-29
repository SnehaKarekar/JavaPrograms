package collection;

import java.util.ArrayList;
import java.util.Collections;

public class SortArrayList {

	public static void main(String[] args) {
		ArrayList<Integer> arraylist = new ArrayList<Integer>();
		arraylist.add(2);
		arraylist.add(5);
		arraylist.add(1);
		arraylist.add(10);
		arraylist.add(20);
		arraylist.add(20);
		arraylist.add(15);
		
		Collections.sort(arraylist,Collections.reverseOrder());
		System.out.println(arraylist);
	}
}
