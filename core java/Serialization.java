import java.io.*;
class Student implements Serializable
{
	int sno=1;
	String sname="chandra";
	double salary=1000.0;
}

class  Serialization
{
	public static void main(String[] args)throws Exception
	{
		FileOutputStream fos=new FileOutputStream("temp.txt");
		ObjectOutputStream oos=new ObjectOutputStream(fos);
		Student st=new Student();
       System.out.println("sno: " + st.sno + " sname: " + st.sname + " salary: " + st.salary);
		oos.writeObject(st);
		oos.close();
	}
}
