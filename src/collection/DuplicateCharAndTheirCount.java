package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class DuplicateCharAndTheirCount {

	public void count(String word) {
		char[] ch = word.toCharArray();
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(char c : ch) {
			if(map.containsKey(c)) {
				map.put(c, map.get(c)+1);
			}
			else {
				map.put(c, 1);
			}
		}
		
		Set<Character> keys = map.keySet();
		Iterator<Character> keys_itr = keys.iterator();
		
		while(keys_itr.hasNext()) {
			Character nextEle = keys_itr.next();
			
			if(map.get(nextEle) > 1) {
				System.out.println(nextEle+" - "+map.get(nextEle));
			}
		}
		
	}
	
	public static void main(String[] args) {
		DuplicateCharAndTheirCount d = new DuplicateCharAndTheirCount();
		d.count("hcl-tech");
	}

}
