class TwoDex2 
{
	public static void main(String[] args) 
	{
		int[][] a={{4,9,26},{3,1,14,4,14}};
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				System.out.print(a[i][j]+" ");
				sum=sum+a[i][j];
			}
		
		   System.out.println();
		}
		System.out.println("sum ="+sum);
	}
}
