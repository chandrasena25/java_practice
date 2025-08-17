import java.util.Scanner;
class  Studentgrade
{
	public static void main(String[] args) 
	{
		int s1,s2,s3,s4,s5,total,avg;
		System.out.println("enter suject marks");
		Scanner sc=new Scanner(System.in);
		s1=sc.nextInt();
		s2=sc.nextInt();
		s3=sc.nextInt();
		s4=sc.nextInt();
		s5=sc.nextInt();
		total=s1+s2+s3+s4+s5;
		System.out.println("total num of marks ="+total);
		avg=total/5;
		System.out.println("avarage ="+avg);
	    if(avg>90)
			System.out.println("O grade");
		else if(avg<90 && avg>80)
			System.out.println("A grade");
		else if(avg<80 && avg>70)
			System.out.println("B grade");
		else if(avg<80 && avg>65)
			System.out.println("c grade");
		else if(avg<65 && avg>40)
			System.out.println("D grade");
		else
			System.out.println("FAIL");
	}
}
