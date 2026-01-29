//program 4
public class ReverseEachWord {

	public static void main(String[] args) {
		String word = "Java is a programming language";
		String[] x = word.split(" ");
		for(String a : x) {
			char[] chararray = a.toCharArray();
			for(int i = chararray.length-1; i >= 0; i--)
			{
				System.out.print(chararray[i]);
			}
			System.out.print(" ");
		}
	}
}
