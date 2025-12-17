import java.util.List;
import java.util.Arrays;


class collectionframe1
{
	public static void display(List<?>s)
	{
		for(Object o:s)
		{
			System.out.println(o);
		}
	}
	
	public static void main(String args[])
	{
	List<String> l1=Arrays.asList("rohit","shani","nikhilesh");
	System.out.println("displaying the string value");
	display(l1);

	List<Integer> l2=Arrays.asList(1,2,3);
	System.out.println("displaying the interger value");
	display(l2);

	List<Double> l3=Arrays.asList(1.33,2.45,3.34);
	System.out.println("displaying the double value");
	display(l3);

	}
}