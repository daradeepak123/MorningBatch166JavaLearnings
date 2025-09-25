package abstractionLearn;

import java.util.Scanner;

public class Cust {

	static Car cr;
	
	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
		System.out.println("which car you want");
	
		String car=sc.next();
		
		if(car.equalsIgnoreCase("benz"))
		{
		cr=new Benz();
		}
		else if(car.equalsIgnoreCase("maruthi"))
		{
		cr=new Maruthi();
		}
		
		cr.seatingCapacity();
		
		sc.close();

	}

}
