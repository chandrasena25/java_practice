class Calculator
{
   public int add(int a,int b)
   {
     int c = a + b;
     System.out.println("addition of two numbers ="+c);
   
   }
}

public class Category3
{
   public static void main(String[] args)
   {
      Calculator cal = new Calculator();
      int x=50,y=40;
	  cal.add(x,y);
   }
}
