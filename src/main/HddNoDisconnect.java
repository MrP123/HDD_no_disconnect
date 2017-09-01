package main;

import java.io.File;
import java.io.IOException;

public class HddNoDisconnect {

	public static void main(String[] args) throws IOException, InterruptedException {
		File f = new File("H:\\Test.txt");
		
		while(true){
			f.createNewFile();
			System.out.println("created");
			Thread.sleep(5*60*1000);
			
			f.delete();
			System.out.println("deleted");
			Thread.sleep(5*60*1000);
		}
	}
}
