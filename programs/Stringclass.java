public class Main
{
   public static void main(String[] args)
   {
      String str = "hyderabad";
      System.out.println("char at index 0 : " + str.charAt(6));

      String s1 = new String("data");
      String s2 = new String("base");
      String s3 = s1.concat(s2);
      System.out.println(s3);
      
      System.out.println(str.startsWith("hyd"));
      System.out.println(str.endsWith("bad"));
      System.out.println(str.contains("era"));
      
      String str1 = "welcome";
      String str2 = "wELCOME";
      System.out.println(str1.hashCode());
      System.out.println(str2.hashCode());
      System.out.println(str1.equals(str2));
      System.out.println(str1.equalsIgnoreCase(str2));
      
      System.out.println(str.indexOf('d'));
      System.out.println(str.lastIndexOf('d'));
      
      System.out.println(str.isEmpty());
      System.out.println(str.length());
      
      String sr1="chandra";
      String sr2=sr1.replace('a','@');
      System.out.println(sr2);
      
      String st1="chandra sena reddy vancha";
      String[] st2=st1.split(" ");
      for(int i=0;i<st2.length;i++)
      {
        System.out.println(st2[i]);
      }
      
      String ss1 = str.substring(3);
      System.out.println(ss1);
      String ss2 = str.substring(3, 6);
      System.out.println(ss2);
      
      char[] ch = str.toCharArray();

      for(int i=0;i<ch.length;i++) {
         System.out.print(ch[i]+" ");
      }
      System.out.println();
      
      String sr3 = str.toUpperCase();
      System.out.println(sr3);

      String sr4 = sr3.toLowerCase();
      System.out.println(sr4);

      String sr5 = str.toString();
      System.out.println(sr5);
   }
}