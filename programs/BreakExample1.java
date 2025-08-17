public class BreakExample1
{
   public static void main(String[] args)
   {
      int a = 2;

      switch(a)
      {
         case 1: System.out.println("case-1");
         case 2: System.out.println("case-2");
         case 3: System.out.println("case-3");
         break;
         case 4: System.out.println("case-4");
         break;
         case 5: System.out.println("case-5");
         default: System.out.println("default case");
      }
      
      System.out.println("outside switch case");
   }
}