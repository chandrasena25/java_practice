public class FibonacciNumbers
{
   public static void main(String[] args)
   {
      int i = 3, f1 = 0, f2 = 1, f3 = 0, num = 20;

      System.out.print(f1 + "  " + f2 + "  ");

      do
      {
         f3 = f1 + f2;
         System.out.print(f3 + "  ");
         f1 = f2;
         f2 = f3;
         i++;
      }
      while(i <= num);
   }
}