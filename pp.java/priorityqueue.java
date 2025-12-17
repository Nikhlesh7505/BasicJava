import java.util.*;
class priorityqueue
{
	public static void main(String args[])
	{
		Queue<String> r=new PriorityQueue<>();
		r.add("shani");
		r.add("narayan");
		r.add("zuber");
		r.add("nikhilesh");
		
		Iterator s=r.iterator();
		while(s.hasNext())
		{
			System.out.println(s.next());
		}
		System.out.println(r);

		r.forEach(n->System.out.println(n));
	}
}