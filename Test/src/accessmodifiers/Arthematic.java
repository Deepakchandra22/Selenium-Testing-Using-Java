package accessmodifiers;


 class sum {
 static	int add(int a,int b) {return a+b;}
 static int mul(int c,int d) {return c*d;}
 static int sub(int a,int e,int f) {return  a+e-f;}
 }
	 
public class Arthematic {
	public static void main(String[] args) {
		System.out.println(sum.add(80, 50));
		System.out.println(sum.mul(80, 50));
		System.out.println(sum.sub(80, 50,60));
	}
}