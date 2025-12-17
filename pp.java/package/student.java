class student implements Comparable<student>
{	
	int age;
	int rn;
	String name;
	
	student(int age,int rn,String name)
	{
	this.age=age;
	this.rn=rn;
	this.name=name;
	}	
	
	public int compareTo(student st)
	{
		this.st=st;
		if(age>st.age)
			return 1;
		else if(age==st.age)
			return 0;
		else
			return -1;
	}

	public static void main(String args[])
	{
		student r=new student(18,232,"nikhilesh");
		
	}
}