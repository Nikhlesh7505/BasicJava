import java.io.*;
import java.util.*;

public class sortedset_eg
{
	public static void main(String args[])
	{
		SortedSet<String> r=new TreeSet<>();
		r.add("shanghai");
		r.add("delhi");
		r.add("kolkatta");
		r.add("chennai");


	System.out.println(r+"\n");
	for (String s:r)
	{
		System.out.println(s);
	}
	System.out.println("second iteration of loop\n");
	Iterator s=r.iterator();
	while(s.hasNext())
	{
		System.out.println(s.next());
	}

	}
}