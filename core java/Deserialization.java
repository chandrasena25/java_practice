import java.io.*;
class  Deserialization
{
	public static void main(String[] args) throws Exception
	{
		FileInputStream fis=new FileInputStream("temp.txt");
		ObjectInputStream ois=new ObjectInputStream(fis);
		Student st=(Student)ois.readObject();
        System.out.println(st);
        System.out.println("sno: " + st.sno + " sname: " + st.sname + " salary: " + st.salary);
		ois.close();
	}
}
