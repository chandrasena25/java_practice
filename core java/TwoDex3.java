class TwoDex3
{
	public static void main(String[] args) 
	{
		int[][] a={{6,14,3,4,19,9},{1,6,17,3,4}};
		int sum=0;
		for(int i=0;i<a.length;i++)
		{
			for(int j=0;j<a[i].length;j++)
			{
				System.out.print(a[i][j]+" ");
				sum=sum+a[i][j];
			}
			System.out.println();
		   System.out.println("sum ="+sum);
		}
	}
}