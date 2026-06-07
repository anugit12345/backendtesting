package practice_ser;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class NFSGame implements Serializable
{
	String name;
	int level;
	long score;
	int life;
	public NFSGame(String name, int level, long score, int life) //constructor
	{
		super();
		this.name = name;
		this.level = level;
		this.score = score;
		this.life = life;
	}
	
	
}
public class Run1_Ser {
public static void main(String[] args) throws IOException {
	NFSGame user1obj=new NFSGame("Anusha", 20, 100000, 5);
	FileOutputStream fileout = new FileOutputStream("./f.txt");//store this to file.java representaion of physical file
	
	ObjectOutputStream objout = new ObjectOutputStream(fileout);//to covert javaobject into binary
	objout.writeObject(user1obj);//write javaobject backto binary format
	System.out.println("===END===");
}
}
