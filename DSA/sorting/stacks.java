import java.util.Stack;

public class stacks
{
	public static void main(String args[])
	{
		Stack <Integer> s=new Stack<Integer>();
		s.push(10);
		s.push(20);
		s.push(39);
		s.push(38);
		
		while(!s.isEmpty())
		{	
		System.out.println(s.pop());
		}
	}



}