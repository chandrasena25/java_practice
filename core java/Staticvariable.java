class Two
{
	int i=10;
	static int j=20;
}
public class Staticvariable
{
	public static void main(String[] args) 
	{
		Two obj1=new Two();
		Two obj2=new Two();
		System.out.println(obj1.i+"---"+obj1.j);
		System.out.println(obj2.i+"---"+obj2.j);

		obj2.i=90;
		obj2.j=100;

        System.out.println(obj1.i+"---"+obj1.j);
		System.out.println(obj2.i+"---"+obj2.j);           
	}
}
