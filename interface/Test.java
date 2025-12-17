class A
{
    int a,b,c;
	void add()
	{ 
    		a = 10;
    		b = 20;
    		c=a+b; 
    		System.out.println("sum of the two no is: "+c);
	}
	void sub()
	{ 
    		a=20;
    		b=9;
    		c=a-b; 
    		System.out.println("sub of the two no is: "+c);

	}
} 

class B extends A
{ 
	 void mul()
	{ 
  		a = 2; 
		b = 3;
		c=a*b; 
		System.out.println("mul of the two no is: "+c);

	}

	void div()	
	{
		a = 10; 	
		b = 2;
		c=a/b; 
		System.out.println("div of two no is: "+c);

	}

}

class C extends B
{ 
 	void rem()
	{
		a = 20 ;
		b = 4;
		c=a%b;
		System.out.println("rem od two no is: "+c);

	}
}

class Test 
{ 
 	public static void main(String[] args)
    	{ 
    		C r=new C();
    		r.add(); 
    		r.sub(); 
    		r.mul(); 
    		r.div(); 
    		r.rem();
    	}
}