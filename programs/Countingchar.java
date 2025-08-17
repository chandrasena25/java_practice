import java.util.*; 
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
	    int count=0;
		System.out.println("enter a string :");
		String str=sc.next();
		System.out.print("enter a character : ");
        char ch = sc.next().charAt(0);
		for(int i=0;i<str.length();i++)
		{
		   if(ch==str.charAt(i))
		   {
		       count++;
		   }
		}
		System.out.println("count of entered character is " +count);
	}
}