//program 7
public class OccuranceOfDistinctLetter {
	static String word = "Java is a programming language";
	public static void find() {
		char[] a = word.toCharArray();
		String newString = "";
		for(int i = 0; i < a.length; i++) {
			if(a[i] == ' ')
				continue;
			else
				newString = newString + a[i];
		}
		char[] charArr = newString.toCharArray();
		for(int i = 0; i < charArr.length; i++) 
		{
			char letter = charArr[i];
			int index = i;
			int count = 1;
			for(int j = 0; j < charArr.length; j++){
				if(index == j)
					continue;
				else
				{
					if(letter == charArr[j])
					{
						count = count + 1;
					}
				}
			}
			if(count <= 1) {
				System.out.println(letter+" is distinct and its index is "+word.indexOf(letter));
			}
		}
	}
	
	public static void main(String[] args) {
		find();
	}
}
