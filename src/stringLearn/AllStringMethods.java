package stringLearn;

public class AllStringMethods {

	public static String reversedString(String str)
	{
		if(str.length()>0) {
			String rev="";
			for(int i=0;i<str.length();i++)
			{
				rev=str.charAt(i)+rev;
			}
			return rev;
		}
		else
		{
			return null;
		}
		
	}


	public static void palindromeCheck(String s,String ss)
	{
		if(s.equals(ss))
		{
			System.out.println(s+" is a palindrome");
		}
		else
		{
			System.out.println(s+" is not a palindrome");
		}
		
	}


}
