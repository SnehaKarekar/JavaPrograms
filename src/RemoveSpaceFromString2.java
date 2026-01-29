
public class RemoveSpaceFromString2 {
	
	public void removeSpace(String s) {
		s = s.trim();
		String[] word = s.split(" ");
		String newString = "";
		for(String x : word) {
			newString = newString + x;
		}
		
		System.out.println(newString);
	}
	
	public static void main(String[] args) {
		RemoveSpaceFromString2 r = new RemoveSpaceFromString2();
		r.removeSpace("		Java is Programming language    ");
	}

}
