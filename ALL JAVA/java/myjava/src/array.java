import java.util.Scanner;

public class array {
                    public static void main(String[] args) {
                                        
                    //                     int a[]= {30, 50,60,80,99};
                    //                     for( int i=0;i<a.length;i++){
                    //                                         System.out.print(a[i] + " ");
                    //                     }
                    //                     int sum=0;
                    //                     float avg;
                    //                     for( int i=0;i<a.length;i++){
                    //                                         sum +=a[i];
                    //                     }
                    //                     System.out.println();
                    //                    System.out.println("sum is = " + sum);
                                        
                    //                    avg = sum/a.length;
                    //    System.out.println(" the average is = " + avg);

 
System.out.println("enter the total number of element ");
                    Scanner sc= new Scanner(System.in);
                    int n=sc.nextInt();
                    int a[]= new int[n];

                    for(int i=0;i<n;i++){
                                        a[i]=sc.nextInt();
                    }

                    for(int i=0;i<n;i++){
                                        System.out.print( a[i] + " ");
                    }
                    
}
}
