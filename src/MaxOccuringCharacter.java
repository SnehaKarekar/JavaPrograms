/*
 * input:	test string
 * output:	t
*/
public class MaxOccuringCharacter {
	
	public static void maxOccuringCharacter(String word) {
		char[] chArr = word.toCharArray();
		int countNum = 0; 
		char setChar = ' ';
		for(int i = 0; i < chArr.length; i++) {
			char a = chArr[i];
			int count = 0;
			for(int j = 0; j < chArr.length; j++) {
				if(chArr[i] == chArr[j]) {
					count = count+1;
				}
			}
			if(count>countNum) {
				countNum = count;
				setChar = a;
			}
		}
		System.out.println(setChar);
	}
	public static void main(String[] args) {
		maxOccuringCharacter("test string");
	}
}
