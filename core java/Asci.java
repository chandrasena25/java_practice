import java.util.*;
class Asci
{
	public static void main(String[] args) 
	{
		char ch;
		System.out.println("enter a character");
		Scanner sc=new Scanner(System.in);
		ch=sc.next().charAt(0);
		int ascii=ch;
		System.out.println("asci values"+ascii);
	}
}

