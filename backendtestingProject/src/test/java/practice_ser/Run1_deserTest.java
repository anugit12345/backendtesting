package practice_ser;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Run1_deserTest {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		// TODO Auto-generated method stub
FileInputStream input=new FileInputStream("./f.txt");//reading data from file.want to getback binary data avilable in txt back to javaobject

ObjectInputStream objin=new ObjectInputStream(input);//it is a super class
NFSGame user1obj=(NFSGame) objin.readObject();//it will return the object of the nfsgame.doing downcasting

System.out.println(user1obj.name);
System.out.println(user1obj.level);
System.out.println(user1obj.score);
System.out.println(user1obj.life);
	}

}
