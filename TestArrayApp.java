/*

IndexOutOfBoundsException:

*/

import java.util.*;
public class TestArrayApp
{
	public static void main(String x[])
	{
		try{
			ArrayList al=new ArrayList();
			al.add(10);
			al.add(20);
			
			Object obj=al.get(2);
			System.out.println(obj);
		}
		
		catch(Exception ex)
		{
			System.out.println("Error is" +ex);
		}
	}
}


/*
D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>javac TestArrayApp.java
Note: TestArrayApp.java uses unchecked or unsafe operations.
Note: Recompile with -Xlint:unchecked for details.
*/
