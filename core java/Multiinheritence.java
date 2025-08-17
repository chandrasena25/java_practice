class Thathaya 
{
	void properties1()
	{
		System.out.println("1 house");
		System.out.println("16 acres");
	}
}
class Daddy extends Thathaya
{
	void properties2()
	{
		System.out.println("plots");
		System.out.println("bike");
	}
}
class Chandra extends Daddy
{
	void properties3()
	{
		System.out.println("bike");
	}
}
public class Multiinheritence
{
	public static void main(String[] args)
	{
		Chandra c=new Chandra();
			c.properties1();
		    c.properties2();
			c.properties3();
	}
}