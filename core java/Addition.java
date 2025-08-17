import java.util.Scanner;
class  Addition
{
	public static void main(String[] args) 
	{
		int a,b,sum;
        System.out.println("enter the number a and b");
		Scanner sc=new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		sum=a+b;
		System.out.println("sum of two numbers = "+sum);
	}
}
