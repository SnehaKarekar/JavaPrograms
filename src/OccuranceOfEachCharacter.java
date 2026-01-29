import java.util.HashMap;
import java.util.Map;

public class OccuranceOfEachCharacter {

	public void occurance(String sentence) {
		sentence = sentence.trim();
		String[] words = sentence.split(" ");
		String newString = "";
		for(String x : words) {
			newString = newString + x;
		}

		Map<Character, Integer> map = new HashMap<Character, Integer>();
		
		for(int i = 0; i < newString.length(); i++) {
			char ch = newString.charAt(i);
			int index = i;
			int count = 1;
			for(int j = 0; j < newString.length(); j++) {
				if((index != j) && (ch == newString.charAt(j))) {
					count = count + 1;
				}
			}
			
			if(!map.containsKey(ch)) {
				map.put(ch, count);
			}
		}
		
		System.out.println(map);
	}
	public static void main(String[] args) {
		OccuranceOfEachCharacter o = new OccuranceOfEachCharacter();
		o.occurance("		Java is Programming language    ");
	}
}
