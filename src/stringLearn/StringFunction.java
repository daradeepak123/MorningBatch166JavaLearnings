package stringLearn;

public class StringFunction {

	public static void main(String[] args) {
		
		
		
		
		String str="Quality thought Quality though";
		String s=str.concat(" Hello");
		
		char ch=str.charAt(1);
		System.out.println(ch);
		System.out.println(str.codePointAt(10));
		System.out.println(str.codePointBefore(10));
		
		System.out.println(s);
		
		
		System.out.println(str.contains("qu"));
		System.out.println(str.contentEquals("thought Quality"));
		System.out.println(str.endsWith("Quality"));
		System.out.println(str.equals("Quality thought"));
		System.out.println(str.equalsIgnoreCase("quality thought"));
		System.out.println(str.indent(2));
		System.out.println(str.indexOf("Quality"));
		System.out.println(str.isBlank());
		System.out.println(str.lastIndexOf('Q'));
		System.out.println(str.length());
		System.out.println(str.repeat(3));
		System.out.println(str.replace('t', 'r'));
		System.out.println(str.replace("Quality", "we"));
		System.out.println(str.stripLeading());
		System.out.println(str.substring(3));
		System.out.println(str.substring(4, 9));
		
		String arr[]=str.split(" ");
		for(String ss:arr)
		{
			System.out.println(ss);
		}
		
		
		
	}

}
