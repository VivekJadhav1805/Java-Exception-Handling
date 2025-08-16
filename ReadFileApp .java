/*

FileNotFoundException: 

*/



import java.util.*; 
public class ReadFileApp 
{ 
	public static void main(String x[]) 
	{ 
		try{ 
			FileReader fr= new FileReader("D:\\movies\\myfilehandling\\buffaprp.txt"); 
			int data; 
			while((data=fr.read())!=-1) 
	
			{ 
				char ch=(char)data; 
				System.out.print(ch); 
			} 
		}	 
   
		catch(FileNotFoundException ex) 
		{
			System.out.println("Error is "+ex); 
		} 
		
		catch(IOException ex) 
		{
			System.out.println("Error is  "+ex); 
		} 
	} 
}


/*
D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>javac ReadFileApp.java
error: file not found: ReadFileApp.java
Usage: javac <options> <source files>
use --help for a list of possible options
*/