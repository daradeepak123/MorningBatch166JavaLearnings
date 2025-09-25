package stringLearn;

public class CharacterCount {

	public static void main(String[] args) {
		
		
		String str="Address: 302, 3rd Floor, Nilgiri Block, ADITYA ENCLAVE, Kumar Basti, Ameerpet, Hyderabad, Telangana 500016";
		
		int alpha=0;
		int num=0;
		int spl=0;
		
		for(int i=0;i<str.length();i++)
		{
		
			if(Character.isAlphabetic(str.charAt(i)))
			{
				alpha++;
			}
			else if(Character.isDigit(str.charAt(i)))
			{
				num++;
			}
			else
			{
				spl++;
			}
			
			
			
		}
		
		System.out.println(alpha);
		System.out.println(num);
		System.out.println(spl);
		
		System.out.println(alpha+num+spl);
		System.out.println(str.length());
		
		

	}

}
