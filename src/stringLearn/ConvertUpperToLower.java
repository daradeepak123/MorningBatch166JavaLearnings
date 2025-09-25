package stringLearn;

public class ConvertUpperToLower {

	public static void main(String[] args) {
		
		
		String str="Address: 302, 3rd Floor, Nilgiri Block, ADITYA ENCLAVE, Kumar Basti, Ameerpet, Hyderabad, Telangana 500016";
		
	
		for(int i=0;i<str.length();i++)
		{
			if(Character.isUpperCase(str.charAt(i)))
			{
				System.out.print(Character.toLowerCase(str.charAt(i)));
			}
			else if(Character.isLowerCase(str.charAt(i)))
			{
				System.out.print(Character.toUpperCase(str.charAt(i)));
			}
			else
			{
				
				System.out.print(str.charAt(i));
			}
		}
		
		
		
		
		
		
		
		

	}

}
