public class Break1
{
   public static void main(String[] args)
   {
      int a = 4;

      switch(a)
      {
         case 1: System.out.println("case-1");
		 break;
         case 2: System.out.println("case-2");
		 break;
         case 3: System.out.println("case-3");
         break;
         case 4: System.out.println("case-4");
         break;
         case 5: System.out.println("case-5");
		 break;
         default: System.out.println("default case");
      }
      
      System.out.println("outside switch case");
   }
}