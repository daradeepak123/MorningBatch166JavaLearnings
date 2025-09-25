package arraysLearn;

import java.util.Random;

public class StoreRandomNumber {

	public static void main(String[] args) {
		Random r=new Random();
		
		int a=r.nextInt(5000);
		
		System.out.println(a);
		
		
		int num[]=new int[100];
		
		for(int i=0;i<100;i++)
		{
			num[i]=r.nextInt(1000);
		}
		int sum=0;
		for(int abc:num)
		{
			sum+=abc;
		}
		System.out.println(sum);

	}

}
