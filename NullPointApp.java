/*

NullPointerException:

*/


import java.util.*;
public class NullPointApp
{
	static int a[];
	
	public static void main(String x[])
	{
		try
		{
			a[0]=100;
			System.out.println(a[10]);
		}
		
		catch(Exception ex)
		{
			System.out.println("Error is " +ex);
		}
	}
}



/*

D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>javac NullPointApp.java

D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>java NullPointApp
Error is java.lang.NullPointerException: Cannot store to int array because "NullPointApp.a" is null

*/