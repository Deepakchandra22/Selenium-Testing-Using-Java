package constructors;
import java.util.HashMap;
public class Linkedtest {

	public static void main(String[] args) {
		HashMap<String,String> Mobiles = new HashMap<String,String>(); {
		Mobiles.put("IPHONE","USA");
		Mobiles.put("SAMSUNG" , "South Korea");
		Mobiles.put("VIVO" , " China");
		Mobiles.put("OPPO" ," Beijing");
		System.out.println(Mobiles);
	}
	}
}

