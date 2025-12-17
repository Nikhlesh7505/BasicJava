import java.util.Scanner;  
 
public class MatrixMultiplicationScanner
 {  
      
    public static void main(String[] args) 

		{  
      
      			  Scanner scanner = new Scanner(System.in);  
       
      			  System.out.println("Enter number of rows and columns for first matrix:");  
        
        			int row1 = scanner.nextInt();  
      
        			int col1 = scanner.nextInt();  
        
        			int[][] M1 = new int[row1][col1];  
      
        			System.out.println("Enter elements of first matrix:");  
        
       			 for (int i = 0; i < row1; i++) 
			{  
           		 	for (int j = 0; j < col1; j++) 
				{  

               		 				M1[i][j] = scanner.nextInt();  
 				}  
       			}  
        
       		
			 System.out.println("Enter number of rows and columns for second matrix:");  
        
       			 int row2 = scanner.nextInt();  
       
       			 int col2 = scanner.nextInt();  
       
       
       			 int[][] secondMatrix = new int[row2][col2];  
        
       			 System.out.println("Enter elements of second matrix:");  
       
       			 for (int i = 0; i < row2; i++) 
			  {  
            			for (int j = 0; j < col2; j++) 
				{  
                			secondMatrix[i][j] = scanner.nextInt();  
            			}  
       			 }  
       
       			 int[][] product = multiplyMatrices(M1, secondMatrix);  
         
        		System.out.println("Product of the two matrices:");  
        		displayMatrix(product);  
      
      
    		}  
  
  		  public static int[][]  multiplyMatrices(int[][] M1, int[][] secondMatrix) {  
         
       			 int r1 = M1.length;  
        		 int c1 = M1[0].length;  
       			 int r2 = secondMatrix.length;  
        		 int c2 = secondMatrix[0].length;  
        		 int[][] product = new int[r1][c2];  
        
        		for(int i = 0; i < r1; i++)
			 {  
           			 for (int j = 0; j < c2; j++) 
				  {  
               				 for (int k = 0; k < r2; k++)
					 {  
                      
                    				product[i][j] += M1[i][k] * secondMatrix[k][j];  
               				 }  
           			 }  
     			   }  
       
      		return product;
    }  

    public static void displayMatrix(int[][] matrix) {  
       
        for (int[] row : matrix) {  
           
            for (int column : row) {  
               
                System.out.print(column + " ");  
            }  
             
            System.out.println();  
        }  
    }  
}  