public class StringExample1
{
   public static void main(String[] args)
   {
      String s1 = "hyderabad";
      System.out.println(s1);  //hyderabad

      String s2 = new String("chennai");
      System.out.println(s2);  //chennai

      char[] ch = {'b','a','n','g','a','l','o','r','e'};
      String s3 = new String(ch);
      System.out.println(s3);  //bangalore
   }
}