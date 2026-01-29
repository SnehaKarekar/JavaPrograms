
public class RemoveJunkCharacters {

	public static void main(String[] args) {
		String str= "This#string%contains^special*characters&.89";
		str = str.replaceAll("[^a-zA-Z0-9]", " ");  
		System.out.println(str); 
	}

}
