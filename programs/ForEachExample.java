public class ForEachExample
{
   public static void main(String[] args)
   {
      int elements[] = {1, 2, 3, 4, 5};

      for(int n : elements) {
         System.out.print(n + "   ");
      }

      System.out.println();

      String[] cities = {"hyderabad", "chennai", "bangalore", "mumbai"};

      for(String str : cities) {
         System.out.println(str);
      }
   }
}