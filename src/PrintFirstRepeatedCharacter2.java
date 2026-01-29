/*
 *  Program 11
	Input: ch = “geeksforgeeks” 
	Output: e 
	e is the first element that repeats
*/

public class PrintFirstRepeatedCharacter2 {
	static String word = "shootskill";
	
	public static void printFirstRepeatedChar() {
		char[] charArr = word.toCharArray();
		
		for(int i = 0; i < charArr.length - 1; i++) {
			if(charArr[i] == charArr[i+1])
			{
				System.out.println(charArr[i] + " is first repeated character");
				break;
			}
		}
	}
	
	public static void main(String[] args) {
		printFirstRepeatedChar();
	}
}
