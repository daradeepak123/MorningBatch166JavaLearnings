package loopsLearn;

public class TenTablesAtATime {
	
	
	
	public static void generateTable(int num)
	{
		for(int i=1;i<=20;i++)
		{
			System.out.println(num+"*"+i+"="+i*num);
		}
	}
	

	public static void main(String[] args) {
		
		
		for(int j=1;j<=10;j++)
		{
			generateTable(j);
			System.out.println("____________");
		}
		
		
		
		
		
		
		
		

	}

}
