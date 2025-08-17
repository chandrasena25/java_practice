class Employee
{
   int id = 1;
   String name = "ravi";

   public void work() {
      System.out.println("working..");
   }
}

public class ForNameNewInstanceExample
{
   public static void main(String[] args) throws Exception
   {
      Class c = Class.forName("Employee");
      Object o = c.newInstance();
      Employee e = (Employee)o;
      System.out.println(e);
      System.out.println(e.id + " -- " + e.name);
      e.work();
   }
}

 