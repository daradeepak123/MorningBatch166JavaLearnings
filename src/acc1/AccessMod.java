package acc1;

public class AccessMod {
	
	protected long l=122011;
	
	public int a =500;
	
	boolean bool=false;
	
	public void hello()
	{
		System.out.println("hello mthod");
	}
	
	static AccessMod o=new AccessMod();
	public static void main(String args[])
	{
		System.out.println(o.a);
		System.out.println(o.bool);
		o.hello();
		System.out.println(o.l);
	}

}
