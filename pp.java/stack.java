import java.util.*;
class stack
{
	public static void main(String args[])
	{
		Stack<String> r=new Stack<>();
		r.push("nikhilesh");
		r.push("shani");
		r.push("zuber");
		System.out.println(r);

		r.pop();
		System.out.println(r);

		r.push("arpit");
		r.push("amit");
		r.push("deepak");
		Iterator t=r.iterator();
		while(t.hasNext())
		{
			System.out.println(t.next());
		}

		System.out.println("the stack's elements is given below \n");
		//r.forEach( n->System.out.println(n));
		

		Iterator s=r.iterator();
		while(s.hasNext())
		{
			System.out.println(s.next());
		}
	}
}