class One 
{
	int i=10;
	static int j=20;
	public void methodOne()
	{
		System.out.println("from methodone");
		System.out.print(i);
		System.out.print(j);
	}
}
 public class InstancemethodOne
{
    public static void main(String[] args) 
	{
		One obj=new One();
		obj.methodOne();
	}
}
