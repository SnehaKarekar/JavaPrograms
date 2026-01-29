package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class RepeatedCharAndTheirCount {

	public void countOfRepeatedChar(String str)	{
		HashMap<Character, Integer> map = new HashMap<Character, Integer>(); 
		char[] charArr = str.toCharArray();
		
		for(char ch : charArr) {
			if(map.containsKey(ch)) {
				map.put(ch, map.get(ch)+1);
			}
			else {
				map.put(ch,1);
			}
		}
		
		
		Set<Character> keys = map.keySet();
		Iterator<Character> keys_itr = keys.iterator();
		
		while(keys_itr.hasNext()) {
			char key = keys_itr.next();
			
			if(map.get(key) > 1 & !(key==' ')) {
				System.out.println(key+" - "+map.get(key));
			}
		}
		
		
	}
	public static void main(String[] args) {
		RepeatedCharAndTheirCount r = new RepeatedCharAndTheirCount();
		r.countOfRepeatedChar("Welcome to moolya");
	}

}
