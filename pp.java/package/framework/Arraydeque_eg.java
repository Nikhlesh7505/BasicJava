import java.io.*;
import java.util.*;

public class Arraydeque_eg
{
	public static void main(String args[])
	{
		Queue<String> r=new ArrayDeque<>();
		r.add("shanghai");
		r.add("delhi");
		r.add("kolkatta");
		r.add("chennai");
	System.out.println(r.peek());
	System.out.println(r.element());

	System.out.println(r+"\n");
	for (String s:r)
	{
		System.out.println(s);
	}
	r.remove();
	r.poll();
	Iterator s=r.iterator();
	while(s.hasNext())
	{
		System.out.println(s.next());
	}

	}
}