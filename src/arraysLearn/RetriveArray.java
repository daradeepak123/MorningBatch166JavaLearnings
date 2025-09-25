package arraysLearn;

public class RetriveArray {

	public static void main(String[] args) {
		
		int num[]=new int[100];
		
		for(int i=0;i<num.length;i++)
		{
			num[i]=i+1;
		}
		
		int even[]=AllArraysLogic.retArray(num, 'e');
		int odd[]=AllArraysLogic.retArray(num, 'o');
		int nn[]=AllArraysLogic.retArray(num, 'a');
		
		
		for(int n:even)
		{
			System.out.println(n);
		}
		
		
		for(int n:odd)
		{
			System.out.println(n);
		}
		
		
		for(int n:nn)
		{
			System.out.println(n);
		}
		
		
		
		

	}

}
