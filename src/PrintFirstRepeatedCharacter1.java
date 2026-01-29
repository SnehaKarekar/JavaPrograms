/*
 *  Program 11
	Input: ch = “shootskill”
	Output: s is the first character that occurs
*/
public class PrintFirstRepeatedCharacter1 {
	static String word = "GeeksForGeeks";
	
	public static void printFirstRepeatedChar() {
		char[] charArr = word.toCharArray();
		for(int i = 0; i < charArr.length - 1; i++) 
		{
			char letter = charArr[i];
			int count = 0;
			for(int j = 0; j < charArr.length; j++) {
				if(letter == charArr[j]) {
					count = count + 1;
				}
			}
			if(count > 1) {
				System.out.println("1st repeated character is = "+letter);
				break;
			}
		}		
	}
	public static void main(String[] args) {
		printFirstRepeatedChar();
	}
}