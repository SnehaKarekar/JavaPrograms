//Program 12

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class WheatherStringHaveUniqueCharacter {
	static String word = "Java is a programming language";
	static HashMap<Character,Integer> map = new HashMap<Character,Integer>();
	
	public static void wheatherStringHaveUniqueChar() {
		char[] charArr = word.toCharArray();
		
		for(int i =0; i < charArr.length; i++) {
			int count = 0;
			for(int j =0; j < charArr.length; j++) {
				if(charArr[i] == charArr[j]) {
					count = count + 1;
				}
			}
			map.put(charArr[i], count);
		}
		
		Set<Character> keyset = map.keySet();
		Iterator<Character> keyset_i = keyset.iterator();
		
		while(keyset_i.hasNext()) {
			Character ch = keyset_i.next();
			Integer num = map.get(ch);
			if(num == 1) {
				System.out.println("The string have unique character");
				break;
			}
		}
	}
	
	public static void main(String[] args) {
		wheatherStringHaveUniqueChar();
	}
}
