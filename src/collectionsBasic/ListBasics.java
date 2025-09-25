package collectionsBasic;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class ListBasics {

	public static void main(String[] args) {
		
		List<Integer> lst=new LinkedList<Integer>();
		
		lst.add(50);
		lst.add(20);
		lst.add(10);
		lst.add(500);
		lst.add(5000);
		lst.add(5);
		lst.add(0);
		lst.add(50);
		lst.add(50);
		
		lst.remove(1);
		
		boolean b=lst.contains(5000);
		System.out.println(b);
		
		
		
		List<Integer> list=new Vector<Integer>(lst);
		for(int i:list)
		{
			System.out.println(i);
		}
		
		
		
		int a[]= {60,70,80,10,1,2,41,55};
		
		boolean flag=false;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==80)
			{
				flag=true;
			}
			
		}
		if(flag)
		System.out.println(80+ " is present");
		else
			System.out.println(80+" is not present");
		

	}

}
