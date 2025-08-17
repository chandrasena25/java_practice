interface One
{
	public void methodone();
	
}
class Two implements One
{
    public void methodone()
	{
		System.out.println("methodone");
	}

}
class Innerclass
{
	public static void main(String[] args) 
	{
		new Two(){
			public void methodone()
			{
				System.out.println("calling method one");
			}
		               }.methodone();
		 
	}
}
