package loopsLearn;

import java.util.Scanner;

public class PrimeNumberCheck {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("enter desired number"); 
		int num=sc.nextInt();
		int flag=0;
		int count=0;
		for(int i=2;i<num;i++)
		{
			count++;
			if(num%i==0)
			{
				flag=1;
				break;
			}
			
		}
		System.out.println(count);
		if(flag==0)
		{
			System.out.println(num+" is prime number");
		}
		else
		{
			System.out.println(num+ "is not prime number");
		}
		

	}

}
