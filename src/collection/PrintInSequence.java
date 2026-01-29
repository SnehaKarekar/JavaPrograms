package collection;
//		1 2 3 4 hi 6 7 8 9 hi .........1000

public class PrintInSequence {

	public void printInSequence(int numbers, String word, int gap) {
		for(int i=1; i<=numbers; i++) {
			if(i%5 != 0)
				System.out.print(i+" ");
			else
				System.out.print(word+" ");
		}
	}
	
	public static void main(String[] args) {
		PrintInSequence p = new PrintInSequence();
		p.printInSequence(1000, "hi", 4);
	}
}
