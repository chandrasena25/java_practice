import java.util.*; 
public class Main
{
	public static void main(String[] args) {
	    Scanner sc=new Scanner(System.in);
		System.out.println("enter a extension file :");
		String str=sc.next();
		int n=str.indexOf('.');
		String s=str.substring(n);
		System.out.println(s);
	}
}