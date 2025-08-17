import java.util.*;
class Student
{
	void marks()
	{
		int s1,s2,s3,s4,s5,avg,total;
        System.out.println("Enetr the subject marks");
		Scanner sc = new Scanner(System.in);
		s1=sc.nextInt();
		s2=sc.nextInt();
		s3=sc.nextInt();
		s4=sc.nextInt();
		s5=sc.nextInt();
		total=s1+s2+s3+s4+s5;
		System.out.println("total marks are ="+total);
		avg=total/5;
		System.out.println("average ="+avg);
		if(avg>90)
        System.out.println(" o grade");
         else if(avg>80 && avg<=89)
        System.out.println("A grade");
         else if(avg>70 && avg<=79)
        System.out.println("B grade");
         else if(avg>60 && avg<=69)
        System.out.println("C grade");
         else if(avg>50 && avg<=59)
        System.out.println("D grade");
         else if(avg>40 && avg<=49)
        System.out.println("E grade");
         else
        System.out.println("fail");

	}

}
class Swap extends Student
{
	void swapping()
	{
		int a,b,swap;
		System.out.println("Enter a,b values");
		Scanner sc = new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		swap=a;
		a=b;
		b=swap;
		System.out.println("a ="+a);
		System.out.println("b ="+b);
	}

}
public class Singleinheritance
{
	public static void main(String[] args)
	{
		int num,i,count=0;
		System.out.println("Enter the number to get prime or not");
		Scanner sc = new Scanner(System.in);
		num=sc.nextInt();
		for(i=1;i<=num;i++)
		{
			if(num%i==0)
			count=count+1;
		}
		if(count==2)
		{
        System.out.println("prime number");
		}
		else
		{
		System.out.println("not prime number number");
		}
        Swap s=new Swap();
		s.marks();
		s.swapping();

	}
}