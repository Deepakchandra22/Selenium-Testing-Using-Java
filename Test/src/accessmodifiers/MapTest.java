package accessmodifiers;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Iterator;

public class MapTest{
	public static void main(String args[]) {
		Map map = new HashMap();
		map.put("Name", "Dinesh");
		map.put("Age", 20);
		map.put("Address","Vizag");
		map.put("Course","ECE");
		Map map2 = new HashMap();
		map2.put("Name", "Sagar");
		map2.put("Age", 22);
		map2.put("Address", "VZM");
		map2.put("Course", "EEE");
		System.out.println(map);
		System.out.println(map2);
		System.out.println(map.keySet());
		System.out.println(map2.values());
//		Iterator it=((Set) map).iterator(); 
//		  while(it.hasNext()) { 
//		   System.out.println("item "+it.next()); 
//		  } 
//		  for(int i=0;i<map.size();i++) { 
//		   System.out.println(map.get(i));
		}
}
