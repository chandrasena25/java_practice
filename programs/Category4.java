class Calculator
{
   public int add(int a, int b)
   {
      int c = a + b;
      return c;
   }
}

public class Category4
{
   public static void main(String[] args)
   {
      Calculator cal = new Calculator();
      int res = cal.add(100, 200);
      System.out.println(res);
      System.out.println(cal.add(10, 20));
   }
}