class Linearsearch 
{
	public static void main(String[] args) 
	{
		int[] a={2,4,2,6,34,2,45};
		int item=45,count=0;
		for(int i=0;i<a.length;i++)
		{
			if(a[i]==item)
			{
             System.out.println("index of iem is "+i);
			 count +=1;
			}
		}
		if(count==0)
		{
		System.out.println("no linear search found");
		}
	}
}
