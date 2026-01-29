//program 8 
public class IndexOfSpecifiedLetter {
	static String word = "Java is a programming language";
	public static void findIndex(char letter)
	{
		System.out.println(word.indexOf(letter));
	}
	
	public static void main(String[] args) {
		findIndex('a');
	}
}
