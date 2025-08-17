class Calculator
{
   public int add()
   {
      int a = 10, b = 20, c = 0;
      c = a + b;
      return c;
   }
}

public class Category2
{
   public static void main(String[] args)
   {
      Calculator cal = new Calculator();
      int res = cal.add();
      System.out.println("addition of two numbers = " + res);
      System.out.println(cal.add());
   }
}