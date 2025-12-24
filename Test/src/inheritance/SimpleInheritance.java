package inheritance;
class Person{
	String Personname;
	String Personaddress;
	public Person(String Personname,String Personaddress) {
		this.Personname=Personname;
		this.Personaddress=Personaddress;
	}
    public void showpersonInfo() {
	  System.out.println("Person Information : ");
	 
 }
}
	 class Student extends Person{
	 String Studentcourse;
	 public Student(String Personname,String Personaddress,String Studentcourse) {
	 super(Personname,Personaddress);
	 this.Studentcourse = Studentcourse;
}
	 public void showEmployeeInfo() {
		 System.out.println("Student Information");
	 }
 }
class Employer extends Student{
	String EmployerRole;
	String Studentname;
	String Studentaddres;
	String Studentcourse;
	public Employer(String Studentname,String Studentaddres,String Studentcourse,String EmployerRole) {
		super(Studentname,Studentaddres,Studentcourse);
		this.Studentname = Studentname;
	this.EmployerRole = EmployerRole;
	this.Studentcourse = Studentcourse;
	this.Studentaddres = Studentaddres;
	}
 public void showEmployerInfo() {
	 System.out.println("Employer Data");
 }
}
public class SimpleInheritance {

	public static void main(String[] args) {
		Employer employer = new Employer("Deepak Chandra","vizag","PHP","Analyst");
			System.out.println(employer.Studentname);
			System.out.println(employer.Studentaddres);
			System.out.println(employer.Studentcourse);
			System.out.println(employer.EmployerRole);
		

}
}

