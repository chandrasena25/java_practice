class One
{
   int a = 10;   //instance variable
   static int b = 20;   //static variable

   public void methodOne()   //instance method or non-static method
   {
      System.out.println("from methodOne");
      System.out.println(a);
      System.out.println(b);
   }
}

public class InstanceMethodExample
{
   public static void main(String[] args)
   {
      One obj = new One();
      obj.methodOne();
   }
}