package constructors;

import java.util.Scanner;

public class ScannerTest {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
    System.out.println("Employer Id :");
     int id = sc.nextInt();
     System.out.println("Employer Name :");
     String name = sc.next();
     System.out.println("Employer Address :");
     String Address = sc.next();
     System.out.println("Employer Details  : " +" Employer id = "+ id+","+" Employer Name : "  + name+" ," + " Employer Address : "+ Address);
    
	}

}
