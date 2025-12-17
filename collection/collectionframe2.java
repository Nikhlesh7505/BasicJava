import java.util.ArrayList;

class collectionframe2
{
	public static void main(String args[])
	{
		ArrayList<String>  r=new ArrayList<String>();
		r.add("rohit");
		r.add("nikhilesh");
		r.add("shani");
		
		String n=r.get(1);
		System.out.println("element is = " +n);
		
		for(String str:r)
		{
			System.out.println(str);
		}
	}
}