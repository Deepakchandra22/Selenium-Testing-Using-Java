package interfacetest;
import java.util.Arrays;
	
public class OddEven{

	public static void main(String[] args) {
	int a[] = {5,6,8,2,9,2,120,96,60,80,56,99,67,55,35,21,37,201};
	System.out.println("ODD numbers");
	for(int i=0;i<a.length;i++) {
		if(a[i]%2!=0) {
			System.out.println(a[i]);
		}
}
	System.out.println("Even numbers");
	for(int i=0;i<a.length;i++) {
		if(a[i]%2 == 0) {
			System.out.println(a[i]);			
		}
	}
	Arrays.sort(a);
	System.out.println("Ascending Order : ");

	System.out.println(" "+Arrays.toString(a));
	
	
	System.out.println("Descending Order");   
	for (int i = 0; i < a.length; i++) { 
        int 	temp = 0;
      for (int j = i+1; j < a.length; j++) {     
              if(a[i] < a[j]) {    
               temp= a[i];    
               a[i] = a[j];    
               a[j] = temp;    
           }    
        }    
      System.out.println(a[i]+ "");    
}        
}
}



