package arraysLearn;

public class AllArraysLogic {

	
	public static int[] retArray(int num[],char c)
	{
		int arr[];
		int count=0;
		switch(c)
		{
			case 'e':
			{
				
				for(int i=0;i<num.length;i++)
				{
					if(num[i]%2==0)
					{
						count++;
					}
				}
				arr=new int[count];
				count=0;
				for(int i=0;i<num.length;i++)
				{
					if(num[i]%2==0)
					{
						arr[count++]=num[i];
					}
				}
				break;
			}
			case 'o':
			{
				for(int i=0;i<num.length;i++)
				{
					if(num[i]%2!=0)
					{
						count++;
					}
				}
				arr=new int[count];
				count=0;
				for(int i=0;i<num.length;i++)
				{
					if(num[i]%2!=0)
					{
						arr[count++]=num[i];
					}
				}
				break;
			}
			default:
			{
				arr=num;
			}
		}
		
		
		return arr;
		
	}
	
	
	
	

}
