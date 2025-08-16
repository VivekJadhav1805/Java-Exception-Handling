/*

NullPointerException:

*/

import java.util.*;
class A
{
	void show()
	{
	  System.out.println("I am show method");
	 }
}

public class NullPointerApp123
{    static A a1;
    public static void main(String x[])
	{ 
	  try
	  {
     	a1.show();
	  }
	  catch(NullPointerException ex)
	  {
		System.out.println("Error is  "+ex);
	  }
	}
}



/*

D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>javac NullPointerApp123.java

D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>java NullPointerApp123
Error is  java.lang.NullPointerException: Cannot invoke "A.show()" because "NullPointerApp123.a1" is null

*/