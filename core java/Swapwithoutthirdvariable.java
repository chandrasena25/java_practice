import java.util.Scanner;
class Swapwithoutthirdvariable 
{
	public static void main(String[] args) 
	{
		int a,b;
		System.out.println("enter the values a and b");
		Scanner sc=new Scanner(System.in);
        a=sc.nextInt();
		b=sc.nextInt();
		a=a*b;
		b=a/b;
		a=a/b;
		System.out.println("a ="+a+"     "+"b="+b);
	}
}


