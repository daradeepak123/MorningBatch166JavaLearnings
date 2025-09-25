package empStudentLearn;

public class Employee2 extends EmployeeVariables{
	
	
	
	Employee2(int eempID,String ename,int eage,String eDOJ,String egender,double eatt ,char edept,double esalary,long ephoneNo,String eemail,String eaddress)
	{
		empID=eempID;
		name=ename;
		age=eage;
		DOJ=eDOJ;
		gender=egender;
		att=eatt;
		dept=edept;
		salary=esalary;
		phNo=ephoneNo;
		email=eemail;
		address=eaddress;
	}
	
	
	int empID;
	String name;
	int age;
	String gender;
	double att;
	char dept;
	double salary;
	long phNo;
	String email;
	String address;
	static String company="QT";
	
	
	public void displayDetails()
	{
		System.out.println("employee ID is            : "+empID);
		System.out.println("employee name is          : "+name);
		System.out.println("employee age is           : "+age);
		System.out.println("employee gender is        : "+gender);
		System.out.println("employee dept is          : "+dept);
		System.out.println("employee salary is        : "+salary);
		System.out.println("employee phone number is  : "+phNo);
		System.out.println("employee email is         : "+email);
		System.out.println("employee address is       : "+address);
		System.out.println("employee company is       : "+company);
		System.out.println("--------------------------------------");
	}
	
	public void displayAttendance()
	{
		System.out.println("Hello "+name+", your attendance is "+att);
		System.out.println("----------------------------");
		
	}

	public static void main(String[] args) {
		Employee2 e=new Employee2(101,"Ram",25,"march 2020","male",90,'t',200000,9999999999l,"Ram@company.com","hyderabad");
		e.displayDetails();
		e.displayAttendance();
		Employee2 e1=new Employee2(102,"Krish",22,"march 2021","male",80,'t',250000,9999999998l,"Krish@company.com","hyderabad");
		e1.displayDetails();
		
		Employee2 e2=new Employee2(103,"John",25,"march 2019","male",60,'t',200000,9999999997l,"John@company.com","hyderabad");
		e2.displayDetails();
		
		Employee2 e3=new Employee2(104,"Jessi",22,"march 2020","male",66,'d',200000,9999999991l,"jessi@company.com","hyderabad");
		e3.displayDetails();
		e3.displayAttendance();

	}

}
