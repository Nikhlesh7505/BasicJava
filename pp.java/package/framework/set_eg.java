import java.io.*;
import java.util.*;

public class set_eg
{
	public static void main(String args[])
	{
		Set<String> r=new LinkedHashSet<>();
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