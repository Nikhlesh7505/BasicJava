import java.util.ArrayList;
import java.util.*;
class list
{
	public static void main(String args[])
	{
		List<String> r=new ArrayList<>();
		r.add("shani");
		r.add("NIkhilesh");
		r.add("rohit");
		System.out.println(r);

		r.forEach(n->System.out.println(n));
		System.out.println();
		r.remove(1);
		
		r.forEach(m->System.out.println(m));
		r.set(0,"nikhilesh");
		

		System.out.println(r.get(1));

		r.add("x");
		r.add("y");
		r.add("shanghai");
		System.out.println(r);

		Collections.sort(r);
		Iterator s=r.iterator();
		while(s.hasNext())
		{
			System.out.println(s.next());
		}
	}
}