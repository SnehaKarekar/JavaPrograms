//program 2
public class PrintWithoutLoop {
	
	public void printNumbers(int start) {
		if(start <= 10) {
			System.out.println(start);
			printNumbers(start+1);
		}
	}
	
	public static void main(String[] args) {
		PrintWithoutLoop p = new PrintWithoutLoop();
		p.printNumbers(1);
	}
}
