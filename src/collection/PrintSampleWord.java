package collection;

public class PrintSampleWord {
	
	public void printSampleWord(String word) {
		int strLength = word.length();
		
		while(strLength > 0) {
			String str = "";
			
			for(int j = 0; j < strLength; j++)	{
				System.out.print(str + word.charAt(j));
			}
			System.out.println();
			
			strLength--;
	}
}
	
	public static void main(String[] args) {
		PrintSampleWord p = new PrintSampleWord();
		p.printSampleWord("Sample");
	}
}
