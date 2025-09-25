package stringLearn;

public class PalindromeCheckNumbers {

	public static void main(String[] args) {

		int count=0;
		for(int i=100;i<=1000;i++)
		{
			String n=Integer.toString(i);
			String rev=AllStringMethods.reversedString(n);
			
			if(n.equals(rev))
			{
				System.out.println(n+ " is a palindrome");
				count++;
			}
			
			
			
		}
		System.out.println(count+" palindromes are there");
		
		
		

	}

}
