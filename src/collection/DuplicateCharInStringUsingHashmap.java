package collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class DuplicateCharInStringUsingHashmap {
	
	public void findDuplicateCharInStringUsingHashmap(String str){
		Map<Character, Integer> map = new HashMap<Character, Integer>();
		char[] charArray = str.toCharArray();
		for(Character ch : charArray) {
			if (map.containsKey(ch)) {  
				map.put(ch, map.get(ch) + 1);  
            } else {  
            	map.put(ch, 1);  
            }  
		}
		
		Set<Character> keys = map.keySet();
		Iterator<Character> keys_itr = keys.iterator();
		while(keys_itr.hasNext()) {
			if(map.get(keys_itr.next()) > 1) {
				System.out.println(map.get(keys_itr.next())+" is duplicate");
			}
		}
		
		
	}
	public static void main(String[] args) {
		DuplicateCharInStringUsingHashmap d = new DuplicateCharInStringUsingHashmap();
		d.findDuplicateCharInStringUsingHashmap("Java");
	}
}
