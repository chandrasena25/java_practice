public class PrimeNumbers
{
   public static void main(String[] args)
   {
      boolean flag = true;

      for(int i=1;i<=100;i++)
      {
         flag = true;

         for(int j=2;j<i;j++)   //i = 7, j = 5, flag = false
         {
            if(i%j == 0)
            {
               flag = false; 
               break;
            }
         }

         if(flag == true && i != 1) {
            System.out.print(i + "  ");
         }
      }
   }
}