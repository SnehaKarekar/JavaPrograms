package collection;

import java.util.ArrayList;
import java.util.Collections;

public class MoveAllZeroToEnd2 {

	public static void main(String[] args) {
		ArrayList<MoveZerosComparable> arraylist = new ArrayList<MoveZerosComparable>();
		MoveZerosComparable m1 = new MoveZerosComparable(2);
		MoveZerosComparable m2 = new MoveZerosComparable(5);
		MoveZerosComparable m3 = new MoveZerosComparable(0);
		MoveZerosComparable m4 = new MoveZerosComparable(4);
		MoveZerosComparable m5 = new MoveZerosComparable(2);
		MoveZerosComparable m6 = new MoveZerosComparable(7);
		MoveZerosComparable m7 = new MoveZerosComparable(0);
		MoveZerosComparable m8 = new MoveZerosComparable(0);
		MoveZerosComparable m9 = new MoveZerosComparable(1);
		MoveZerosComparable m10 = new MoveZerosComparable(9);
		MoveZerosComparable m11 = new MoveZerosComparable(4);
		
		arraylist.add(m1);
		arraylist.add(m2);
		arraylist.add(m3);
		arraylist.add(m4);
		arraylist.add(m5);
		arraylist.add(m6);
		arraylist.add(m7);
		arraylist.add(m8);
		arraylist.add(m9);
		arraylist.add(m10);
		arraylist.add(m11);
		
		Collections.sort(arraylist, Collections.reverseOrder());
		System.out.println(arraylist);
	}

}
