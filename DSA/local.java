class local
{
	public static void main(String args[])
	{
		person r=new person();
		r.setName("Nikhilesh");
		r.setAge(20);
		
		System.out.println("My name is = \t"+ r.getName()+"\n" + "and age is = \t "+r.getAge());
	}

}

class person
{

	private int age;
	private String name;
	
	public void setName(String name )
	{
		this.name=name;	
		
	}
	
	public void setAge(int age)
	{
		this.age=age;
	}

	public String getName()
	{
		return name;
	}

	public int  getAge()
	{
		return age;
	}
}