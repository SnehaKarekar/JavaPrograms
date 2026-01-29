
public class PalindromeString {
	public static void main(String[] args) {
		String word = "radar";
		String newWord = "";
		for(int i = word.length()-1; i >= 0; i--) {
			newWord = newWord + word.charAt(i);
		}
		
		if(word.equalsIgnoreCase(newWord))
			System.out.println(word+" : is a Palindrome String");
		else
			System.out.println(word+" : is not a Palindrome String");
	}
}
