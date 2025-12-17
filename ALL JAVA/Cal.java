class A
{

int x,y;
void add(int a,int b)
{
x=a;
y=b;
System.out.println("addition = " +(x+y));

}


}

class B extends A
{

int x,y;
void sub(int a,int b)
{
x=a;
y=b;
System.out.println("subtraction = " +(x-y));

}


}
class C extends A
{

int x,y;
void mul(int a,int b)
{
x=a;
y=b;
System.out.println("Multiplication = " +(x*y));
}


}
class Cal
{

public static void main(String args[])
{
A r=new B();
r.a=35;
r.b=80

r.add();
r.sub();
r.mul();
}


}