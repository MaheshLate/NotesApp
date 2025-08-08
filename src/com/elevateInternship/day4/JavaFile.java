package com.elevateInternship.day4;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class JavaFile 
{
	
	public static void main(String[] args) throws IOException
	{
		
		String filePath= "D:\\Elevate-Intership\\NotesApp\\notes.txt";
		String notes= "WelCome to java Programming Language.\n"
				+ "This is I/O file";
		
		FileWriter write = new FileWriter(filePath);
		
		try(write){
			
			write.write(notes);
			System.out.println("Notes written to: "+ filePath);
			
		}
		catch(Exception e) 
		{
		System.out.println("Error occured....");
			e.printStackTrace();
		}
		
     FileReader read = new FileReader(filePath);
     
		BufferedReader reader= new BufferedReader(read);
		String line;
         while ((line = reader.readLine()) != null) {
             System.out.println(line);
         }
		 
	}

}
