import java.util.Scanner;

	public class StudentGradeCalculator
	{
		public static void main(String[]args)
		{
			Scanner a = new Scanner(System.in);
			System.out.println("enter the total number of subject:");
			int totalSubject=a.nextInt();
			int sum=0;
			float avg;
			int[] marks=new int[totalSubject];
			System.out.println("enter the mark of the subject:");
			for(int i=0;i<totalSubject;i++)
			{
				int m=a.nextInt();
				if(m<=100)
				{
					marks[i]=m;
				}	
				else		
				{
					System.out.println("The marks is not correct");
					marks[i]=a.nextInt();
				}
				sum +=marks[i];
			}
		
			avg = sum/totalSubject;
			System.out.println("Total marks is = " + sum +"\nTotal average percentage is = " +avg +"%");
			
			 if(avg>=91 && avg <=100)
			{
				System.out.println("Grade 'A1'");
			}
			else if(avg>=81 && avg <=90)
			{
				System.out.println("Grade 'A2'");
			}
			else if(avg>=71 && avg <=80)
			{
				System.out.println("Grade 'B1'");
			}
			else if(avg>=61 && avg <=70)
			{
				System.out.println("Grade 'B1'");
			}

			else if(avg>=51 && avg <=60)
			{
				System.out.println("Grade 'C1'");
			}
			else if(avg>=41 && avg <=50)
			{
				System.out.println("Grade 'C2'");
			}
			else if(avg>=33 && avg <=40)
			{
				System.out.println("Grade 'D'");
			}
			else
			{
				System.out.println("Grade 'F'");
			}
		}
	}