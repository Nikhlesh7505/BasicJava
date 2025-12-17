class student implements comparable<student>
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
		if(age>st.age)
			return 1;
		else if(age==st.age)
			return 0;
		else
			return -1;
	}
}