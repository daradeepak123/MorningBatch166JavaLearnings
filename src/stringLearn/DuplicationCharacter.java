package stringLearn;

public class DuplicationCharacter {

	public static void main(String[] args) {
		
		
		String str="hello";
		
		
		char ch=str.charAt(0);
		
		int fIndex=str.indexOf(ch);
		int lIndex=str.lastIndexOf(ch);
		
		if(fIndex!=lIndex)
		{
			System.out.println(ch+" is getting duplicated");
		}
		else
		{
			System.out.println(ch+" is not getting duplicated");
		}
		

	}

}
