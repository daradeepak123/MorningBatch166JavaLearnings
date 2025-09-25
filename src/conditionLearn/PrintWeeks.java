package conditionLearn;

import java.util.Scanner;

public class PrintWeeks {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter number between 1-7");
		int num=sc.nextInt();
		
		if(num==1)
		{
		System.out.println("mon");
		}
		else if(num==2)
		{
		System.out.println("tue");
		}
		else if(num==3)
		{
		System.out.println("wed");
		}
		else if(num==4)
		{
		System.out.println("thu");
		}
		else if(num==5)
		{
		System.out.println("fri");
		}
		else if(num==6)
		{
		System.out.println("sat");
		}
		else if(num==7)
		{
		System.out.println("sun");
		}
		else
		{
			System.out.println("enter numbers between 1-7 only");
		}

		
	}

}
