import java.util.Scanner;

public class matrix {
               public static void main(String[] args) {
                    int i,j;
                    int k;
                    System.out.println("enter the total number of matrix");
                    Scanner sc=new Scanner(System.in);
                    int n=sc.nextInt();
                    int a[][]= new int[n][n];
                    System.out.println("enter the element");
                    for(i=0;i<n;i++){


                                        for(j=0;j<n;j++){
                         a[i][j]=sc.nextInt();
                                        }
                    }
                    System.out.println();
                    for(i=0;i<n;i++){
                                        for(j=0;j<n;j++){
                     System.out.print(a[i][j] + " ");
                                        }
                                     
                                        System.out.println(); 
                    }
  

               int b[][]= new int[n][n];
               System.out.println("enter the second matrix elements");
               for(i=0;i<n;i++){
                    for(j=0;j<n;j++){
                    b[i][j]= sc.nextInt();
                    }
}
System.out.println();
for(i=0;i<n;i++){
                    for(j=0;j<n;j++){
                                        System.out.print(b[i][j] + " ");
                    }
                    System.out.println();
}
 int c[][]= new int[n][n];
// System.out.println("the addition of matrix");
// for(i=0;i<n;i++){
//                     for(j=0;j<n;j++){
//                      c[i][j] = a[i][j] + b[i][j];
//                     }
// }

System.out.println("THE MULTIPLICATION OF MATRIX ");
for(i=0;i<n;i++){
     for(j=0;j<n;j++){
          c[i][j]=0;
          for( k=0;k<n;k++)
          c[i][j] = (c[i][j]+(a[i][k]*b[k][j]));
     }
}
System.out.println();
for(i=0;i<n;i++){
                    for(j=0;j<n;j++){
                    System.out.print(c[i][j] + " ");
                    }
                    System.out.println();
}


               }
}


