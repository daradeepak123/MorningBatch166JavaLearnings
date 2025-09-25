package empStudentLearn;

public class Employee {
	
	
	
	Employee(int eempID,String ename,int eage,String egender,char edept,double esalary,long ephoneNo,String eemail,String eaddress)
	{
		empID=eempID;
		name=ename;
		age=eage;
		gender=egender;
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
	
	

	public static void main(String[] args) {
		Employee e=new Employee(101,"Ram",25,"male",'t',200000,9999999999l,"hyderabad","Ram@company.com");
		e.empID=101;
		e.name="Ram";
		e.age=25;
		e.gender="male";
		e.dept='t';
		e.salary=2000000;
		e.phNo=9999999999l;
		e.email="Ram@company.com";
		e.address="hyderabad";
		e.displayDetails();
		
		Employee e1=new Employee(102,"Krish",22,"male",'t',250000,9999999998l,"hyderabad","Krish@company.com");
		e1.empID=102;
		e1.name="Krish";
		e1.age=22;
		e1.gender="male";
		e1.dept='t';
		e1.salary=2500000;
		e1.phNo=9999999998l;
		e1.email="krish@company.com";
		e1.address="hyderabad";
		e1.displayDetails();
		
		Employee e2=new Employee(103,"John",25,"male",'t',200000,9999999997l,"hyderabad","John@company.com");
		e2.empID=103;
		e2.name="John";
		e2.age=25;
		e2.gender="male";
		e2.dept='t';
		e2.salary=2000000;
		e2.phNo=9999999997l;
		e2.email="john@company.com";
		e2.address="London";
		
		e2.displayDetails();
		
		Employee e3=new Employee(104,"Jessi",22,"male",'d',200000,9999999991l,"hyderabad","Ram@company.com");
		e3.empID=104;
		e3.name="Jessi";
		e3.age=22;
		e3.gender="female";
		e3.dept='d';
		e3.salary=2000000;
		e3.phNo=9999999991l;
		e3.email="jessi@company.com";
		e3.address="Delhi";
		

		e3.displayDetails();
		

	}

}
