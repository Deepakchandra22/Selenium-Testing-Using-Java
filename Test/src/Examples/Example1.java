package Examples;
import java.util.Scanner;
public class Example1{
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
		int n1 = sc.nextInt();
		System.out.println("Entered Number : "+n1);
		System.out.println("Enter Number 2 : ");
		int n2 = sc.nextInt();
		System.out.println("Entered Number 2 : "+n2);
		if(n1%2==0) {
			System.out.println(" Number 1 "+n1+" is Even Number  ");
			System.out.println("  ");
		}
		else {
			System.out.println(" Number 1 "+n1+" is Odd Number");
			System.out.println("  ");
			
		}
		if(n2%2==0) {
			System.out.println(" Number 2 "+n2+" is Even Number  ");
			System.out.println("  ");
		}
		else {
			System.out.println(" Number 2 "+n2+" is Odd Number ");
			System.out.println("  ");
		}
	   int add = n1+n2;
	   int Sub = n1-n2;
	   int mul = n1*n2;
	   int div = n1/n2;
	   System.out.println("Adding Of Two  Numbers : "+add);
	   System.out.println("  ");
	   if(n2>n1) {
		   System.out.println("Substraction of Two Numbers : "+Sub);
		   System.out.println("  ");
	   }else {
	   System.out.println("Number 2 Must Be qreater then Number 1");
	   System.out.println("  ");
		}
	   System.out.println("Multiple of Numbers "+mul);
	   System.out.println("  ");
	   if(n1>n2) {
		   System.out.println("Division  of Two Numbers : "+div);
	   }else {
	   System.out.println("Number 1 Must Be qreater then Number 2");
}
	   System.out.println(" ");
	   System.out.println("You're Running This Code Means Your Stronger than this Coder");
}
}