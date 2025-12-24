package com.Filehandling;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Filetest{
	public static void main(String args[]) {
		try {
			File file = new File("Deep.txt ");
			if(file.createNewFile()) {
				System.out.println("New File Created Successfully..."+file.getName());
			}
			else {
				System.out.println("File Already Created in this Name So Try with Different Name.");
				System.out.println("Absolute Path  : "+file.getAbsolutePath());	
				System.out.println("Read Path : "+file.canRead());
				
		FileWriter filewrite = new FileWriter("Deep.txt");
	    filewrite.write("Successfully Completed Graduation in Raghu Institute College..\n");
	    filewrite.write("Done Diploma in Electronics Communication Engineering..");
	    filewrite.close();
	    System.out.println("Content Written In the file...");
	    System.out.println("Length of a File."+file.length());
	    FileWriter filewrite1 = new FileWriter("Deepak.txt");
	    filewrite1.write("Successfully Completed Graduation in Raghu Institute College..\n Done Diploma in Electronics Communication Engineering..\n Added Another line..");
	    filewrite1.close();
	    System.out.println("Content Written in the Document Successfull....");
	}
		
//	    if(file.delete()) {
//	    System.out.println("File Deletion Successfully ");

		}
//	    else {
//	    	System.out.println("File Deletion Error");
//	    	System.out.println("Absolute Path : "+file.getAbsolutePath());
	  

			catch (IOException e){
			System.out.println("File Not Created ");
			e.printStackTrace();
		 }
	}
}




		
	



