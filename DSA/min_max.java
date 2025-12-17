
public class min_max
 {  
    
    public static void main(String[] args)
	 {  
        int[] arr =new int[]{2,3,6,10};  
        int n=arr.length;
	int max= arr[0];
	int min=arr[0];

		for(int i=0;i<n;i++)
		{
			if(arr[i]>max)
			{
				max=arr[i];
				
			}
			else //if(arr[i]<min)
			{
				min=arr[i];
			}
		}
		System.out.println("maximum element =  \t"+max);
		System.out.println("minimum element =  \t"+min);
   	 }  
}  