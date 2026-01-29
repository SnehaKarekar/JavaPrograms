package collection;

public class Print1234_1234InTwoRows {
	public void print(int numbers, int rows) {
		int sum = 0;
		
		for(int j = 1; j <= numbers; j++) {
			sum = (sum*10) + j;
		}
		
		for(int i = 1; i <= rows; i++) {
			System.out.println(sum);
		}
	}
	
	public static void main(String[] args) {
		Print1234_1234InTwoRows p = new Print1234_1234InTwoRows();
		p.print(4,2);
	}

}
