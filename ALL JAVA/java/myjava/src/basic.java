import java.util.Scanner;

public class basic {
   public static void main(String[] args) {
                    int i,num;
                    System.out.println(" enter the number which do you want to print table ");
                    Scanner n=new Scanner(System.in);
                    num = n.nextInt();
                    for(i=1;i<=10;i++){
                                        System.out.println(num + "*"+ i +"= " + num*i);
                    } 
   }
      
}
