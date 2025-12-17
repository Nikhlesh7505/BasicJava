public class greater
{  
    
	public static void main(String argvs[])  
	{  
  
		int arr[] = new int[]{4,5,2,20,11};  

		int size = arr.length;  
  
		for(int i = 0; i < size; i++)  
		{  
			int temp = -1;  
			for(int j = i + 1; j < size; j++)  
			{  
  			  if(arr[j] > arr[i])  
    				{  
      				 temp = arr[j];   
      					 break;  
    				}  
      
			}  
			if(temp != -1)  
			{  
				System.out.println("The next greater element of " + arr[i] + " is: " + temp);  
			}  
			else  
			{  
				System.out.println("The next greater element of " + arr[i] + " does not exist. " +temp);  
				}  
		}  
	}  
}  