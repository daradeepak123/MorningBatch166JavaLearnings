package stringLearn;

public class StringReverse {

	public static void main(String[] args) {
		
		String str="Racecar";
		String rev="";
		rev=AllStringMethods.reversedString(str);
		System.out.println(rev);
		
		if(str.equalsIgnoreCase(rev))
		{
			System.out.println("Given String is a palindrome "+ str);
		}
		else
		{
			System.out.println("not a palindrome");
		}
		
	}

}
