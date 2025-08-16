/*
ArrayIndexOutOfBoundsException :
*/


import java.util.*;
public class ArrayIndexApp
{
	public static void main(String x[])
	{
		//Scanner viv = new Scanner(System.in);
		
		
		try{
			
			int a[]=new int[]{10,20,30};
			System.out.println(a[3]);
			
		}
		
		catch(ArrayIndexOutOfBoundsException ex)
		{
			System.out.println("Error is" +ex);	
			
		}
		
		
	}
}


/*

D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>javac ArrayIndexApp.java

D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>java ArrayIndexApp
Error isjava.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3

*/