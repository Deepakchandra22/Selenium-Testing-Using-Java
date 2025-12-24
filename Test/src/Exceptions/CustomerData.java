package Exceptions;
public class CustomerData {

	    public static void main(String args[]) throws Exception{
	        customer customer  = null;
	       
	        customer cus = new customer();
	            Object name;
				if(customer == null) {
	               throw  new  Exception("Customer Doesn't Exist");
				}
	                
	               else{
	                     cus.getName();
	                }
				
	                    System.out.println("Customer Exception Testing");
	                    if(cus!=null){
	                        name=null;
	                    }else{
	                        System.out.println("Customer isn't Null");
	                    }
	    }
}


	

  