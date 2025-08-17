 import java.util.*;
 class  Tax
{
	public static void main(String[] args) 
	{
		double sal,tax;
		System.out.println("enter the salary");
		Scanner sc=new Scanner(System.in);
		sal=sc.nextDouble();
		if(sal>20000 && sal <=46000){
			tax=sal*0.07;
		System.out.println("tax ="+tax);
		sal=sal-tax;
		System.out.println("salary after tax ="+sal);
		}
        else if(sal>46000 && sal <= 60000){
			tax=sal*0.12;
		System.out.println("tax ="+tax);
		sal=sal-tax;
		System.out.println("salary after tax ="+sal);
		}
        else if(sal>60000 && sal<=89000){
			tax=sal*0.18;
		System.out.println("tax ="+tax);
		sal=sal-tax;
		System.out.println("salary after tax ="+sal);
		}
		else if(sal>89000 && sal<=100000){
			tax=sal*0.22;
		System.out.println("tax ="+tax);
		sal=sal-tax;
		System.out.println("salary after tax ="+sal);
		}
		else if(sal>100000 && sal<=250000){
			tax=sal*0.26;
		System.out.println("tax ="+tax);
		sal=sal-tax;
		System.out.println("salary after tax ="+sal);
		}
		else if(sal>250000)
			{
			tax=sal*0.30;
			System.out.println("tax ="+tax);
			sal=sal-tax;
			System.out.println("salary after tax ="+sal);
			}
			else
		{
			System.out.println("there is no tax");
		}

		
	}
}