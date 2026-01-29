package collection;

public class MoveAllZerosToEndOfArray {
	int count = 0 ;
	
	public void moveAllZerosToEndOfArray(int[] myArray) {
		for(Integer i : myArray) {
			System.out.println("i = "+i);
			if(i != 0) {
				myArray[count++] = i;
			}
		}
		
		for (int i = count; i < myArray.length; i++) {
			myArray[i] = 0;
        }
		
		for(int j = 0; j < myArray.length; j++) {
//			System.out.print(myArray[j]+" ");
		}
	}
	
	public static void main(String[] args) {
		MoveAllZerosToEndOfArray m = new MoveAllZerosToEndOfArray();
		int[] myArray = {2,5,0,4,2,7,0,0,1,9,4};
		m.moveAllZerosToEndOfArray(myArray);
	}

}
