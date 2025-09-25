package operatorsLearn;

public class Execution extends AllOperatorsLogics{

	static AllOperatorsLogics o=new AllOperatorsLogics();
	
	public static void main(String[] args) {
		int a=500,b=1000;

		System.out.println(a!=b);
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a/b);
		System.out.println(a*b);
		System.out.println(a%b);
		
		
		System.out.println(true | true);
		System.out.println(true | false);
		System.out.println(false | true);
		System.out.println(false | false);
		

		System.out.println(true & true);
		System.out.println(true & false);
		System.out.println(false & true);
		System.out.println(false & false);
		
		
		add();
		System.out.println(lessThan(50001, 5000));
		
		boolean bool=o.orOperation(lessThan(500, 5000),lessThan(50001, 500000));
		System.out.println(bool);
		
		a=1000;
		
		
		a += 1000;
		
		System.out.println(a);
		
		a -=500;
		System.out.println(a);
		
		System.out.println(o.addAssignmentOper(500, 500));
		
		a=100;
		System.out.println(a--);
		System.out.println(a);
		System.out.println(lessThan(--a, ++a));
		
		
	}

}
