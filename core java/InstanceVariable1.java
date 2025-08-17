class One
{
	int i=20;
	int j=40;
}
public class InstanceVariable1
{
	public static void main(String[] args) 
	{
		One obj1=new One();
		One obj2=new One();
		System.out.println(obj1.i +"---"+ obj1.j);
		System.out.println(obj2.i +"---"+ obj2.j);
		obj2.i=100;
		obj2.j=200;
		System.out.println(obj1.i +"---"+ obj1.j);
		System.out.println(obj2.i +"---"+ obj2.j);
	}
}
