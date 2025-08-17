class Calculator
{
   public void add(int a, int b)
   {
      int c = a + b;
      System.out.println("addition of two numbers = " + c);
   }
}

public class Category31
{
   public static void main(String[] args)
   {
      Calculator cal = new Calculator();
      int x = 50, y = 60;
      cal.add(x, y);
      //cal.add(30, 40);
   }
}