package map;
import java.util.Map;
import java.util.HashMap;

	 public class Maptest{
	 public static void main(String args[]) {
		 Map<String,Integer> Map = new HashMap<String,Integer>();
	;
		 Map.put("Apple",1);
		 Map.put("Samsung", 2);
		 Map.put("Hauwai", 3);
		 Map.put("VIVO", 4);
		 Map<Integer,String> Laps = new HashMap<Integer,String>();
		 Laps.put(1, "Apple");
		 Laps.put(2, "HP");
		 Laps.put(3, "Dell");
		 Laps.put(4, "Acer");
		 
		 System.out.println("Mobiles");	
//	     Maps.remove("Apple");
		 Map.entrySet().stream().forEach(System.out::println);
		 
		 System.out.println("   ");
		 System.out.println("Laptops");
		 
//		 Laps.remove(2);
		 Laps.entrySet().stream().forEach(System.out::println);
	 }
 }