import java.util.*;

class array_lost
{
	public static void main(String args[])

	{
		ArrayList <String> r=new ArrayList<String >();
		r.add("rohit");
		r.add("zuber");
		r.add("shani");
		r.add("arpit");
		r.add("arbish");
		r.add("prachi");

		System.out.println(r);

		r.add(3,"shani mourya");
		System.out.println(r);

		r.set(3,"mourya");
		System.out.println(r);

		r.remove(3);
		System.out.println(r);

		System.out.println(r.get(2));
		
		System.out.println();
		for(String val:r)
		{
			System.out.println(val);

		}


		System.out.println();
		for(int i=0;i<r.size();i++)
		{
			System.out.println(r.get(3));
		}
	}
}