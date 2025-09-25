package arraysLearn;

public class ArrayReverseTransfer {

	public static void main(String[] args) {
		int size=100;
		
		int abc[]=new int[size];
		int abc1[]=new int[size];
		
		for(int i=0;i<abc.length;i++)
		{
			abc[i]=i+1;
		}
		
		int n=99;
		
		for(int i=0;i<abc.length;i++)
		{
			abc1[n--]=abc[i];
		}
		for(int i=0;i<abc.length;i++)
		{
			System.out.println(abc[i]+abc1[i]);
		}

	}

}
