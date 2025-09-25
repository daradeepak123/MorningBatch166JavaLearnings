package conditionLearn;

import java.util.Scanner;

public class StudentGrade {
	
	
	public static  char getGrade(int mark)
	{
		char grade=' ';
		if(mark>35)
		{
			if(mark >=90)
			{
				grade='a';
			}	
			else if(mark >80 & mark<=90 )
			{
				grade='b';
			}
			else if(mark >70 & mark<=80 )
			{
				grade='c';
			}
			else if(mark >60 & mark<=70 )
			{
				grade='d';
			}
			else if(mark >35 & mark<60 )
			{
				grade='e';
			}


		}
		else
		{
			grade='f';
		}
		return grade;
	}
	
	
	
	

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter your name");
		String name=sc.next();
		System.out.println("enter your telugu marks");
		int telugu=sc.nextInt();
		System.out.println("enter your hindi marks");
		int hindi=sc.nextInt();
		System.out.println("enter your english marks");
		int english=sc.nextInt();
		System.out.println("enter your social marks");
		int social=sc.nextInt();
		System.out.println("enter your physics marks");
		int physics=sc.nextInt();
		System.out.println("enter your maths marks");
		int maths=sc.nextInt();
		
		
		char teluguGrade=getGrade(telugu);
		char hindiGrade=getGrade(hindi);
		char englishGrade=getGrade(english);
		char socialGrade=getGrade(social);
		char physicsGrade=getGrade(physics);
		char mathsGrade=getGrade(maths);
		
		
		System.out.println("hello "+name+", you got "+teluguGrade+" grade in Telugu");
		System.out.println("hello "+name+", you got "+hindiGrade+" grade in Hindi");
		System.out.println("hello "+name+", you got "+englishGrade+" grade in english");
		System.out.println("hello "+name+", you got "+socialGrade+" grade in social");
		System.out.println("hello "+name+", you got "+physicsGrade+" grade in physics");
		System.out.println("hello "+name+", you got "+mathsGrade+" grade in maths");
		
		
		
		
		
		
	}

}
