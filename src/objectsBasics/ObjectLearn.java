package objectsBasics;

public class ObjectLearn {
	
	public int aaa=600000;
	boolean b=true;
	int a=500;
	static int xyz=600;
	protected int p=10000;
	
	public void hello()
	{
		System.out.println("This is hello method");
	}

	public static void main(String[] args) {
		
		ObjectLearn o=new ObjectLearn();
		ObjectLearn o1=new ObjectLearn();
		
		System.out.println(ObjectLearn.xyz);
		
		System.out.println(o.a);
		
		o.hello();
		
		ObjectBasics1 oo=new ObjectBasics1();
		System.out.println(oo.abc);
		oo.abc=6000;
		System.out.println(oo.abc);

	}

}
