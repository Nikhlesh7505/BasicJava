import java.util.Scanner;

public class sort {
                    public static void main(String[] args) {
                                        int temp;
                                        int i;
                                        System.out.println("enter the total number of array");
                                        Scanner sc= new Scanner(System.in);
                                        int n=sc.nextInt();
                                        int a[]=new int[n];
                    System.out.println("enter the element");
                    for(i=0;i<n;i++){
                                        a[i]=sc.nextInt();
                    }
                    for( i=n;i>0;i--){
                                        for(int j=0;j<i-1;j++){
                                        if(a[j]>a[j+1])
                                        {
                                        temp=a[j];
                                        a[j]=a[j+1];
                                        a[j+1]=temp;

                                        }
                                        }
                    }
for(int j=0;j<n;j++){
                    System.out.print(a[j]+ " ");
}

                    }
}
