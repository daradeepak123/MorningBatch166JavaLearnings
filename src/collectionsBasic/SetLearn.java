package collectionsBasic;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class SetLearn {

	public static void main(String[] args) {
		
		List<Integer> st=new ArrayList<Integer>();
		
		st.add(500);
		st.add(200);
		st.add(300);
		st.add(900);
		st.add(100);
		st.add(500);
		st.add(500);
		
		
		
		for(int i:st)
		{
			System.out.println(i);
		}
		System.out.println("-------------------------------");
		
		Set<Integer> list=new HashSet<Integer>();
		list.addAll(st);
		
		
		
		for(int i:list)
		{
			System.out.println(i);
		}

	}

}
