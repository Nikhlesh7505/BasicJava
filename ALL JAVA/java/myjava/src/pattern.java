import java.util.Scanner;

public class pattern {
           
                    public static void main(String[] args) {
                                        
                    
                    //                     for(int i=0;i<5;i++)
                    //                     {
                    //                     for(int j=0;j<=i;j++)
                    //                     {
                    //                     System.out.println("*");
                    //                     }
                    //                     System.out.println("\n");
                    //          }
                    int f=0;
                    int l;
                    int i;
                    int mid;
                    System.out.println(" enter total no of elements");

                    Scanner obj=new Scanner(System.in);
                    int n=obj.nextInt();
                    int a[]= new int[n];
                    System.out.println("enter the elements ");
                    for( i=0;i<n;i++){
                                        a[i]=obj.nextInt();

                    }
                    System.out.println("enter the element which do you want to be search");
                    Scanner sc=new Scanner(System.in);
                    int k=sc.nextInt();
                    
                    //linear search
                    // for(int i=0;i<n;i++){
                    //                     if(k==a[i])
                    //                     {
                    //                     System.out.print(k + " is found  at location " + ( i+1));
                    //               f=1;
                    //                     break;
                    //                     }
                                        
                    // }
                    
                    // if(f==0)
                    //                     {
                    //                     System.out.println("element not found ");
                    
                    // }


                    //binary search


                    f=0;
                    l=n-1;
                    while (f<=l) {
                                        mid=(f+l)/2;
                                        if(a[mid]>k)
                                        {
                                                            l=mid-1;
                                        }
                    else if(a[mid]<k){
                                        f=mid+1;

                    }
                    else
                    {
                         System.out.println(k + "is found at " + (mid+1));
                                        break;
                    }
                    if(f>l)
                    {
                                        System.out.println("element is not found ");
                    }
                    }


}

                     

                    }

