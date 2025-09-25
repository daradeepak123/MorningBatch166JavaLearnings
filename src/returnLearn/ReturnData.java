package returnLearn;

import methodWithParamater.Calculator;

public class ReturnData {
	
	
	public int abc(int a,int b)
	{
		int c=a+b;
		return c;
	}
	
	// (500+500)*5000
	
	
	public String hello()
	{
		return "this is hello method";
	}
	
	public void printStringData(String str)
	{
		System.out.println(str);
	}

	public static void main(String[] args) {
		
		ReturnData rd=new ReturnData();
		int aa=rd.abc(500,500);
//		System.out.println(rd.hello());
		rd.printStringData(rd.hello());
		System.out.println(aa);
		
		
		Calculator.mul(aa, rd.abc(2500,2500));
		
		
		
		byte b=50;
		int a=b;
		
		
		
	}

}
