package conditionLearn;

import java.util.Scanner;

public class LisenceApplication {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter your name");
		String name=sc.next();
		System.out.println("enter Age");	
		int age=sc.nextInt();
		System.out.println("enter true/false about driving");
		boolean flag=sc.nextBoolean();
		
		
		if(age>=18 & flag)
		{
			System.out.println("Hello "+name+", you are eligible for applying lisence");
		}
		else
		{
			System.out.println("Hello "+name+", you not are eligible for applying lisence");
		}
		
		

	}

}
