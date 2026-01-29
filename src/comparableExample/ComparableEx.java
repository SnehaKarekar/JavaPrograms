package comparableExample;

import java.util.ArrayList;
import java.util.Collections;

public class ComparableEx {

	public static void main(String[] args) {
		Student student1 = new Student(3, "John");
		Student student2 = new Student(2, "Ana");
		Student student3 = new Student(1, "James");
		
		ArrayList<Student> arraylist = new ArrayList<Student>();
		arraylist.add(student1);
		arraylist.add(student2);
		arraylist.add(student3);
		
		Collections.sort(arraylist);
		System.out.println(arraylist);
	}

}
