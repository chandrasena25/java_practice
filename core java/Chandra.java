class Car
{
string carname=skoda;
int id=7;
void main cardriving()
	System.out.println("driving....");

}
public class Factorymethod
{
	public static void main(String[] args) throws Exception
    class c=class.forName("car");
		object o=c.newInstance();
        Car c=(Car)o;
		System.out.println(c);
		System.out.println(c.id);
		System.out.println(c.carname);
		c.cardriving();
}
