package loopsLearn;

public class NestedLoopBasic {

	public static void main(String[] args) {
		int icount=0;
		int jCount=0;

		for(int i=1;i<=100;i++)
		{
			icount++;
			for(int j=1;j<=100;j++)
			{
				jCount++;
			}	
		}
		System.out.println(icount);
		System.out.println(jCount);


	}

}
