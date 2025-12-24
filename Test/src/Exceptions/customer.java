package Exceptions;

public class customer {

	public static void main(String[] args) throws Exception{
		String Customername = "DC";
		 if(Customername == null) {
			 System.out.println("No New Customer Existes");
		 }
	}


	private static void extracted() throws Exception {
		throw new Exception("Customer Doesn't Exist");
	}


	public void getName() {
		// TODO Auto-generated method stub
		
	}

}




