package loopsLearn;

public class PrintStarPattern {

	public static void main(String[] args) {
		
		for(int i=1;i<=5;i++)
		{
			for(int j=i;j<=5;j++)
			{
				System.out.print("* ");
			}	
			System.out.println();
		}
		
		
		for(int i=1;i<=3;i++)
		{
			for(int j=i;j<=3;j++)
			{
				System.out.print("* ");
			}	
			System.out.println();
		}
		
		for(int i=1;i<=5;i++)
		{
			System.out.println("*");
		}
		

	}

}
