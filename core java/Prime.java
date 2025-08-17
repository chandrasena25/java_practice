import java.util.*;
class  Prime
{
	public static void main(String[] args) 
	{
		System.out.println("prime number between 111 and 999");
		for(int i=111;i<=999;i++)
		{   
			int count=0;
			for(int j=1;j<=i;j++)
			{
			if(i%j==0)
			{
				count=count+1;
			}
		    }
		    if(count==2)
		    {
			System.out.print( "i:"+i+" ");
			}
		}
	}	
}
