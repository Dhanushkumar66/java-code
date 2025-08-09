package FileHandling;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class Demo {
	public static void main(String[] args) {
		File file = new File("C:\\Users\\DHANUSH\\OneDrive\\Desktop\\html.txt","Abc.txt");
		
		//file.mkdir();
		try {
			file.createNewFile();
			
			FileOutputStream fos = new FileOutputStream(file);
			ObjectOutputStream oos = new ObjectOutputStream(fos);
			Employee e1 = new Employee(101,"black",24,"AIDS",120000);
			oos.writeObject(e1);
			
			FileInputStream fis = new FileInputStream(file);
			ObjectInputStream ois = new ObjectInputStream(fis);
			
			try {
				System.out.println(ois.readObject());
			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		catch (IOException e) {
			e.printStackTrace();
		}
		System.out.println(file.exists());
	}

}
