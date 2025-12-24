package interfacetest;
 class Person{
	 private String name;
	 private int age;
	 private String address;
	 public String getName()
	 {
		 return name;
		 }
	 public void setname(String name) 
	 {
		 this.name = name;
		 }
	 public int getAge() {
		 return age;
		 }
	 public void setAge(int age) {
		 this.age = age;
		 }
	 public String getaddress() {
		 return address;
	 }
	 public void setaddress(String address) {
		 this.address = address;
	 }
 }
public class EncapsulationTest {

	public static void main(String[] args) {
		Person person = new Person();
		person.setname("John");
		person.setAge(30);
		person.setaddress("Vizag");
 System.out.println("Name: "+person.getName());
 System.out.println("Age: "+person.getAge());
 System.out.println("Address : "+person.getaddress());
	}

}
