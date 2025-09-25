package methodWithParamater;

public class Calculator {

	public void add(int a,int b)
	{
		int z=a+b;
		System.out.println(z);
	}

	public void add(int a,int b,int c)
	{
		int z=a+b+c;
		System.out.println(z);
	}

	public void add(int a,int b,int c,int d)
	{
		int z=a+b+c+d;
		System.out.println(z);
	}

	public void add(int a,int b,int c,int d,int e)
	{
		int z=a+b+c+d+e;
		System.out.println(z);
	}

	public static void sub(int a,int b)
	{
		System.out.println(a-b);
	}
	
	public static void mul(int a,int b)
	{
		int c=a*b;
		System.out.println(c);
	}


}
