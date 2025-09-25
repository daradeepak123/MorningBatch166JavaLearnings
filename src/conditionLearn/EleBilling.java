package conditionLearn;

import java.util.Scanner;

public class EleBilling {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);

		System.out.println("enter your name");
		String name=sc.next();
		System.out.println("enter your last month reading");
		int lMonth=sc.nextInt();
		System.out.println("enter your current month reading");
		int cMonth;
		do
		{
			System.out.println("last month reading should be less than current month reading "+lMonth);
			cMonth=sc.nextInt();
		}while(lMonth>=cMonth);
		
		
		
		
		
		
		System.out.println("type of use home/com/ind");
		String type=sc.next();
		int units=cMonth-lMonth;
		int payment=0;

		if(type.equals("home")) {
			if(units>0 & units <=200)
			{
				payment=2*units;
			}
			else if(units<200 & units <=400)
			{
				payment=4*units;
			}
			else if(units<400 & units <=600)
			{
				payment=7*units;
			}

			else if(units>600)
			{
				payment=10*units;
			}
		}
		else if(type.equals("com"))
		{
			if(units>0 & units <=200)
			{
				payment=2*units;
			}
			else if(units<200 & units <=400)
			{
				payment=4*units;
			}
			else if(units<400 & units <=600)
			{
				payment=7*units;
			}

			else if(units>600)
			{
				payment=10*units;
			}
		}
		else if(type.equals("ind"))
		{
			if(units>0 & units <=200)
			{
				payment=2*units;
			}
			else if(units<200 & units <=400)
			{
				payment=4*units;
			}
			else if(units<400 & units <=600)
			{
				payment=7*units;
			}

			else if(units>600)
			{
				payment=10*units;
			}
		}
		payment +=150;
		payment +=40;
		System.out.println("hello "+name+", you need to pay "+payment);



	}

}
