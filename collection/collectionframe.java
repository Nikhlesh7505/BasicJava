import java.util.ArrayList;

class collectionframe
{
	public static void main(String args[])
	{
		ArrayList<String>  r=new ArrayList<String>();
		r.add("rohit");
		r.add("nikhilesh");
		r.add("shani");
		System.out.println(r);
		r.add(4);


		r.add(1,"arpit");
		r.add(0,"deepak");
		
		for(String str:r)
		{
			System.out.println(str);
		}
		
		r.remove(1);
		r.remove(2);
		System.out.println(r);
		
		r.set(0,"vignesh");
		System.out.println(r);

		r.clear();
		System.out.println(r);
	}
}