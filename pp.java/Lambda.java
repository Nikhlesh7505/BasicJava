interface A
{
	public String say();
}
public class lambda
{

	public static void main(String  args[])
	{
		A r=()->{
			return "hello everyone i am from India";
			};
		System.out.println(r.say());
	}
}