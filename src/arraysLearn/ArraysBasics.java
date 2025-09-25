package arraysLearn;

public class ArraysBasics {

	public static void main(String[] args) {
		
		
		int a[]=new int[100];
		
		a[0]=1;
		a[1]=2;
		a[2]=3;
		
		a[99]=100;
		
		
		int abc=5000;
		System.out.println(abc);
		
		
		System.out.println(a[2]);
		
		
		for(int i=0;i<100;i++)
		{
			a[i]=i+1;
		}
		
		for(int i=0;i<100;i++)
		{
			System.out.println(a[i]);
		}
		
		

	}

}
