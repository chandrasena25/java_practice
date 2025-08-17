class ThreeDex2
	{
    public static void main(String[] args) 
		{
        int a[][][] = { { { 16, 4, 29, 9 }, { 4 } }, { { 19, 3, 2 } } };
        int sum = 0;
        for (int i = 0; i < a.length; i++) 
			{
            for (int j = 0; j < a[i].length; j++) 
				{
                for (int k = 0; k < a[i][j].length; k++)
					{
                    System.out.println(a[i][j][k] + " ");
                    sum =sum+a[i][j][k];
                    }
                    System.out.println("Sum of elements = " + sum);
                    System.out.println();
                }
            }
          
        }
   }

