package arraysLearn;

import java.util.Random;

public class ArrayTransfer {

	public static void main(String[] args) {
		
		Random r=new Random();
		int size=50;
		String str[]=new String[size];
		String str1[]=new String[size];
		
		for(int i=0;i<str.length;i++)
		{
			str[i]="QT"+r.nextInt(1000);
		}
		
//		for(String s:str)
//		{
//			System.out.println(s);
//		}
		
		for(int i=0;i<str.length;i++)
		{
			str1[i]=str[i];
		}
		
		for(int i=0;i<str.length;i++)
		{
			System.out.println(str1[i]+"\t"+str[i]);
		}
		

	}

}
