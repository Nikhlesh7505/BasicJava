import java.util.*;
import java.io.*;

class Treeset
{
	public static void main(String args[])
	{
		TreeSet<String> r=new TreeSet<>();
		r.add("A");
		r.add("B");
		r.add("C");
		r.add("D");
		r.add("E");
		
		System.out.println("initial = "+r);
		System.out.println("reverse = "+r.descendingSet());
		System.out.println("headset = "+r.headSet("C",true));
		System.out.println("subset = "+r.subSet("B",false,"E",true));		
		System.out.println("tailset = "+r.tailSet("C",false));
	}
}