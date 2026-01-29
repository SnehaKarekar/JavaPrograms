package collection;

import java.util.HashMap;
import java.util.Map;

public class CountNumberOfWordsInStringUsingHashmap {

	public void countNumberOfWordsString(String sentence) {
		String[] word = sentence.split(" ");
		Map<String, Integer> map = new HashMap<String, Integer>();
		for(String str : word) {
			map.put(str, 1);
		}
		
		System.out.println("Number of words in sentence are "+map.size());
	}
	
	public static void main(String[] args) {
		CountNumberOfWordsInStringUsingHashmap c = new CountNumberOfWordsInStringUsingHashmap();
		c.countNumberOfWordsString("Java is a Programming Language");
	}
}
