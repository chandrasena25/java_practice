class Bubblesort5
{
	public static void main(String[] args) 
	{
		int[] a={34,12,32,65,18,10};
		int temp=0;
		for(int i=0;i<a.length-1;i++)
		{
			for(int j=0;j<a.length-1-i;j++)
			{
				if(a[j]>a[j+1])
				{
					temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		System.out.println("second lowest num is "+a[1]);
	}
}
