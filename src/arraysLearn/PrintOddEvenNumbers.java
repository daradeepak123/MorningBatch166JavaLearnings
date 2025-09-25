package arraysLearn;

import java.util.Random;

public class PrintOddEvenNumbers {

	public static void main(String[] args) {
		Random r=new Random(); 
		int num[]=new int[1000];
		
		for(int i=0;i<num.length;i++)
		{
			num[i]=r.nextInt(5000);
		}
		int evenCount=0;
		int oddCount=0;
		for(int i=0;i<num.length;i++)
		{
			if(num[i]%2==0)
			{
				evenCount++;
			}
			else
			{
				oddCount++;
			}
		}
		System.out.println(evenCount+"\t"+oddCount);
		
		int even[]=new int[evenCount];
		int odd[]=new int[oddCount];
		evenCount=0;
		oddCount=0;
		for(int i=0;i<num.length;i++)
		{
			if(num[i]%2==0)
			{
				even[evenCount++]=num[i];
			}
			else
			{
				odd[oddCount++]=num[i];
			}
		}
		
		for(int e:even)
		{
			System.out.println(e);
		}
		System.out.println("--------------------------");
		for(int e:odd)
		{
			System.out.println(e);
		}
		
		
		
		

	}

}
