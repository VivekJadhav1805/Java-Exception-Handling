/*

StackOverflow: 

*/


import java.util.*;
public class TestArrApp333
{
	public static void main(String x[])
	{
		show();
			
	}
	public static void show()
	{
		try{
			show();
		}
		catch(Exception ex)
		{
			System.out.println(ex);
		}
	}
}


/*
D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>javac TestArrApp333.java
D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>java TestArrApp333
Exception in thread "main" java.lang.StackOverflowError
        at TestArrApp333.show(TestArrApp333.java:19)
        at TestArrApp333.show(TestArrApp333.java:19)
        at TestArrApp333.show(TestArrApp333.java:19)
        at TestArrApp333.show(TestArrApp333.java:19)
        at TestArrApp333.show(TestArrApp333.java:19)
*/