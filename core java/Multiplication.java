import java.util.Scanner;
class  Multiplication
{
	public static void main(String[] args) 
	{
		int a,b,mul;
        System.out.println("enter the number a and b");
		Scanner sc=new Scanner(System.in);
		a=sc.nextInt();
		b=sc.nextInt();
		mul=a*b;
		System.out.println("mul of two numbers = "+mul);
	}
}
