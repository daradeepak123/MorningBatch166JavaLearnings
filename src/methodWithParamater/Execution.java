package methodWithParamater;

public class Execution {
	
	public static void main(String[] args) {
		VarData v = new VarData();
		Calculator c = new Calculator();
		c.add(v.a, 5000, 6000);

		Calculator.sub(6000, 5000);

	}

}
