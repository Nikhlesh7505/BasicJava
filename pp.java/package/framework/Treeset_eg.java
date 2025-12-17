import java.util.*;

public class Treeset_eg
{
	public static void main(String args[])
	{
		TreeSet<String> r=new TreeSet<>();
		r.add("shanghai");
		r.add("delhi");
		r.add("kolkatta");
		r.add("chennai");
		

	System.out.println(r+"\n");
	for (String s:r)
	{
		System.out.println(s);
	}
	System.out.println("traversing in ascending order\n");
	
	Iterator s=r.iterator();
	while(s.hasNext())
	{
		System.out.println(s.next());
	}
	System.out.println("traversing in descending order\n");
	Iterator n=r.descendingIterator();
	while(n.hasNext())
	{
		System.out.println(n.next());
	}
		
	System.out.println("retrieve and remove the highest and lowest value");
	System.out.println("lowest value "+r.pollFirst());
	
	System.out.println("highest value "+r.pollLast());
	}
}