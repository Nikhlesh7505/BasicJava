import java.util.*;
  
class Mapinterface
{
	public static void main(String args[])
	{
		Map<String,String>  r=new HashMap<>();
		r.put("us","United States");
		r.put("ind","devbhumi");
		r.put("in","India");
	

		//r.remove("ind");
		/*System.out.println(r);
		System.out.println(r.containsKey("us"));
		System.out.println(r.containsKey("in"));
		System.out.println(r.containsKey("ind"));

		System.out.println(r.get("us"));
	System.out.println(r.getOrDefault("in","others"));
		
		System.out.println(r.keySet());
		System.out.println(r.entrySet());
		System.out.println(r.values());
		*/
		ArrayList<String> keys=new ArrayList<>(r.keySet());
		System.out.println(keys);

		Collection<String> values=r.values();
		System.out.println(values);
		
		Set<Map.Entry<String,String>> entriesss=r.entrySet();
		System.out.println(entriesss);
	}
}