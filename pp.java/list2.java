import java.util.LinkedList;
class list2
{
	public static void main(String args[])
	{
		LinkedList<String> r=new LinkedList<>();
		r.add("shani");
		r.add("NIkhilesh");
		r.add("rohit");
		System.out.println(r);

		r.forEach(n->System.out.println(n));
		System.out.println();
		r.remove(1);
		
		r.forEach(m->System.out.println(m));
		r.addFirst("ankit");
		System.out.println(r);
		
		System.out.println(r.get(1));

	}
}