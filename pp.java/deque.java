import java.util.*;
class deque
{
	public static void main(String args[])
	{
		SortedSet<String> r=new TreeSet<>();
		r.add("shanghai");
		r.add("mumbai");
		r.add("california");
		r.add("los vegas");
		
		collections.sort(r);		

		for(String str:r)
		{
			System.out.println(str);
		}
		System.out.println(r+"\n");
		
		Iterator s=r.iterator();
		while(s.hasNext())
		{
			System.out.println(s.next());
		}

		System.out.println(r+"\n");
		
		r.forEach(n->System.out.println(n));
	}
}