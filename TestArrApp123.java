/*

NoSuchElementException:

*/


import java.util.*;
public class TestArrApp123
{
	public static void main(String x[])
	{
		try{
			List al=new ArrayList();
			Iterator i=al.iterator();
			System.out.println(i.next());
		}
		
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}
}


/*
D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>javac TestArrApp123.java

D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>java TestArrApp123
java.util.NoSuchElementException
*/