package comparatorExample;
import java.util.ArrayList;
import java.util.Collections;

public class ComparatorEx {

	public static void main(String[] args) {
		ArrayList<Student> arraylist = new ArrayList<Student>();
		
		Student student1 = new Student(3, "John");
		Student student2 = new Student(2, "Ana");
		Student student3 = new Student(4, "James");
		Student student4 = new Student(1, "Stephen");
		
		arraylist.add(student1);
		arraylist.add(student2);
		arraylist.add(student3);
		arraylist.add(student4);
	
		Collections.sort(arraylist, new IdComparator());
		System.out.println(arraylist);
		
		Collections.sort(arraylist, new NameComparator());
		System.out.println(arraylist);

	}
}
