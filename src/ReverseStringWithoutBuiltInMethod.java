//program 3
public class ReverseStringWithoutBuiltInMethod {

	public static void main(String[] args) {
		String word = "Java is a programming language";
		char[] a = word.toCharArray();
		System.out.println(word);
		for(int i = a.length-1; i >= 0; i--) {
			System.out.print(a[i]);
		}
	}
}