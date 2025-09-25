package conditionLearn;

import java.util.Scanner;

public class OddEvenCheck {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter desired number");
		int num=sc.nextInt();
		
		boolean flag = (num%2==0);
		
		if(flag)
		{
			System.out.println("Given number "+num+" is a even number");
		}
		else
		{
			System.out.println("Given number "+num+" is a odd number");
		}
		
		

	}

}
