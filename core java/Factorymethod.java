class Car
{
string carname=skoda;
int id=7;
public main cardriving()
	System.out.println("driving....");
}
public class Factorymethod
{
	public static void main(String[] args) throws Exception
	{
		class c = class.forName("Car");
		object o = c.newInstance();
        Car r=("Car");
		System.out.println(r);
		System.out.println(r.id);
		System.out.println(r.carname);
		r.Cardriving();
	}
}
