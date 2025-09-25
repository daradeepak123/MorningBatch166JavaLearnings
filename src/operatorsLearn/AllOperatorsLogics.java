package operatorsLearn;

public class AllOperatorsLogics {
	
	
	public static void add()
	{
		int a=500,b=600;
		int c=a+b;
		System.out.println(c);
	}
	
	
	
	public static boolean lessThan(int a,long b)
	{
		boolean bool = a < b;
		
		return bool;
	}
	
	
	public boolean orOperation(boolean a,boolean b)
	{
		return a | b;
	}
	
	public int addAssignmentOper(int a,int b)
	{
		return a += b;
		
	}

}
