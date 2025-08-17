import java.util.*;
class  Primeornot
{
	public static void main(String[] args) 
	{
		int num,i,count=0;
		System.out.println("enter the number");
		Scanner sc=new Scanner(System.in);
		num=sc.nextInt();
		for(i=1;i<=num;i++)
		{
			if(num%i==0)
			{
				count=count+1;
			}
		}
		if(count==2)
		{
			System.out.println("prime number");
			}
		else
		{
			System.out.println("not prime number");
		}
	}
}
