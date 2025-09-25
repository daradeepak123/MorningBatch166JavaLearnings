package arraysLearn;

public class TwoDArray {

	public static void main(String[] args) {
		
		int a[][]=new int[10][10];
		
		for(int i=0;i<a.length;i++)
		{
			int count=1;
			for(int j=0;j<a[1].length;j++)
			{
				a[i][j]=5;
			}
		}
		
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[1].length;j++)
			{
				System.out.print(a[i][j]+"\t");
			}
			System.out.println();
		}
		
		

	}

}
