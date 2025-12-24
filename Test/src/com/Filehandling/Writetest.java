package com.Filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class Writetest {

	public static void main(String[] args) throws IOException {
		FileWriter write = new FileWriter("Deepak.pdf");
     write.write("Hai This is Deepak Chandra You can call me DC");
     write.close();
   System.out.println("Content Written in Pdf Successfull...");
  
	}

}
