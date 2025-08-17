class Swap3
{
	public static void main(String[] args) 
	{
		int a=7;
		int b=5;
		//swap in single line
		a=a^b^(b=a);
		System.out.println("a="+a +",b="+b);
	}
}