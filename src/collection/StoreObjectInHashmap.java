package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class StoreObjectInHashmap {

	public static void main(String[] args) {
		Book b1 = new Book(101,"Let us C","Yashwant Kanetkar","BPB",8);    
		Book b2=new Book(102,"Data Communications & Networking","Forouzan","Mc Graw Hill",4);    
	    Book b3=new Book(103,"Operating System","Galvin","Wiley",6); 
	    
	    Map<Integer,Book> map = new HashMap<Integer,Book>();
	    map.put(1, b1);
	    map.put(2, b2);
	    map.put(3, b3);
	    
	    Set<Entry<Integer, Book>> keys = map.entrySet();

	    Iterator<Entry<Integer, Book>> keys_itr = keys.iterator();
	    
	    while(keys_itr.hasNext()) {
	    	Book k = map.get(keys_itr.next().getKey());
	    	System.out.println("Id : "+k.id+" | Author : "+k.author);
	    }

	}

}
