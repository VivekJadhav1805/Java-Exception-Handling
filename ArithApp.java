/*
ArithmeticException:
*/



import java.util.*;
 public class ArithApp
 {
	public static void main(String x[])
	{
		Scanner viv=new Scanner(System.in);
		int a,b,c;
		
		try{
			System.out.println("Eneter Two Number");
			a=viv.nextInt();
			b=viv.nextInt();
			c=a/b;
			
			System.out.printf("division is %d /n ",c);
		}
		
		catch(ArithmeticException ex)
		{
			System.out.println("Error is " +ex);
		}
		System.out.println("Logic1");
		System.out.println("Logic2");
		System.out.println("Logic3");
		System.out.println("Logic4");
		
	}
 }
 
 
 
 /*
 D:\JAVA FULL-STACK_NOTES\Java_Core\10. Chapter\Exception Handling>java ArithApp
Eneter Two Number
10
0
Error is java.lang.ArithmeticException: / by zero
Logic1
Logic2
Logic3
Logic4
*/