interface A
{
	public void say();
}
class lambda
{

	public static void main(String  args[])
	{
		A r=()->{
				return "hello everyone i am from India";
			};
		r.say();
	}
}