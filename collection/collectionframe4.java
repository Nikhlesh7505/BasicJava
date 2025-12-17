import java.util.*;

class collectionframe4
{
	
	public static void main(String args[])
	{
	
	Map<String,String>  map=new HashMap<>();
	map.put("1","vijay");
	map.put("2","umesh");
	map.put("3","rohit");
	
	Set<String> keys=map.keySet();
	for(String n:keys)
	{
		System.out.println(n + " " + map.get(n));
	
	}
	//String n=map.get(2);
	//System.out.println(n);
	//System.out.println(map);

	}
}