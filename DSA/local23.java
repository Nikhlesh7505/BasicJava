class local23
{
	public static void main(String args[])
	{
		forest r=new forest();
		r.tree();
		r.dog();
		r.monkey();
		r.cat();
	}
}

abstract class animal
{
	public abstract void dog();
	public abstract void monkey();
	public void cat()
	{
		System.out.println("cat");
	}
	
}

class forest extends animal
{
	public void tree()
	{
		System.out.println("hello tree");
	}
	public void dog()
	{
		System.out.println("hello dog");
	}
	public void monkey()
	{
		System.out.println("hello monkey");
	}

	
}