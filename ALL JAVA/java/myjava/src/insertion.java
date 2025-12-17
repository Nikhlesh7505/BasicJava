import java.util.Scanner;

public class insertion {
                    int n,num,pos;
         public static void main(String[] args) {
           System.out.println("enterr the element numbers");         
Scanner ob=new Scanner(System.in);
int n=ob.nextInt();
                    int a[]=new int[n+1];
for(int i=0;i<n;i++){
                    System.out.print("a["+ i +"]"+"=");
                    a[i]=ob.nextInt();
}
System.out.println("enter the element position");
Scanner b=new Scanner(System.in);
int pos=b.nextInt();

System.out.println("enter the element value which  u want to insert");

Scanner c=new Scanner(System.in);
int num=c.nextInt();
for(int i=n-1;i>=pos;i--){
                    a[i+1]=a[i];
                    
}
a[pos]=num;
n=n+1;
                   
                    
                    for(int i=0;i<n;i++){
                                        System.out.println("a["+i+"]"+"="+a[i]);
                    }
}
}