class Calculator
{
   public void add()
   {
      int a = 10, b = 20, c = 0;
      c = a + b;
      System.out.println("addition of two numbers = " + c);
   }
}

public class Category1
{
   public static void main(String[] args)
   {
      Calculator cal = new Calculator();
      cal.add();
   }
}
 