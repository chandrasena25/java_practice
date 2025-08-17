import java.lang.String;
class One
{
	int a=10;// instance method
	static int b=20;//static method
	public void methodOne(){//instance method
    System.out.println("from methodOne");
	}
	public static void methodTwo(){//static method
    System.out.println("from methodTwo");
	}
}
public class MemberOperator
{
	public static void main(String[] args)
	{
		One obj=new One();
		System.out.println(obj.a);
		System.out.println(One.b);
		obj.methodOne();
		One.methodTwo();
}
}