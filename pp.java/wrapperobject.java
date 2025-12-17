import java.util.*;
class wrapperobject
{
	public static void main(String args[])
	{
		ArrayList r=new ArrayList();
		r.add("shani");
		r.add("will go to shanghai");
		System.out.println(r);

		
		Collections.sort(r);
		System.out.println(r);
		Iterator s=r.iterator();
		
		while(s.hasNext())
		{

		System.out.println(s.next());
		}
	}
}