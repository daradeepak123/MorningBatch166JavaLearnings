package stringLearn;

public class PalindromeSencance {

	public static void main(String[] args) {
		
		String str="mom and dad are going to meet madam";


		String words[]=str.split(" ");
		
		for(String s:words)
		{
			String rev=AllStringMethods.reversedString(s);
			AllStringMethods.palindromeCheck(s, rev);
		}
		

	}

}
