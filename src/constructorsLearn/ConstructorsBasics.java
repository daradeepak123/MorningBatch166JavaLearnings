package constructorsLearn;

public class ConstructorsBasics {
	
	
	int aa;
	
	private ConstructorsBasics()
	{
		System.out.println("THis is constructor");
	}
	
	public ConstructorsBasics(int abc)
	{
		aa=abc;
	}
	
	void hello()
	{
		System.out.println("this is hello method");
	}
	

	public static void main(String[] args) {
		
		
		ConstructorsBasics o=new ConstructorsBasics();
		o.aa=500;
		System.out.println(o.aa);
		ConstructorsBasics oo=new ConstructorsBasics(5000);
		System.out.println(oo.aa);
		o.hello();

	}

}
