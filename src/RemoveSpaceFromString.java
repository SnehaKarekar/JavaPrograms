//program 6
public class RemoveSpaceFromString {

	public static void main(String[] args) {
		String word = "Java is a programming language";
		char[] a = word.toCharArray();
		for(int i = 0; i < a.length; i++) {
			if(a[i] == ' ')
			{
				continue;
			}
			else
			{
				System.out.print(a[i]);
			}
		}
	}

}
