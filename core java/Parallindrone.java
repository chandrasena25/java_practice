import java.util.*;
class  Parallindrone
{
	public static void main(String[] args) 
	{
		int num,r,rev=0;
		System.out.println("enter the num");
		Scanner sc = new Scanner(System.in);
		num=sc.nextInt();
		while(num>0)
		{
			r=num%10;
			rev=(rev*10)+r;
			num=num/10;
		}
		if(rev==num)
		{
			System.out.println("yes");
		}
		else
		{
			System.out.println("no");
		}
        

	}
}
