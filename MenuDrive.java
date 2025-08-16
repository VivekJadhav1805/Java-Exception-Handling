/*
Q1.Write a menu-driven Java program that demonstrates the following exceptions:
    1.ArithmeticException
    2.NullPointerException
    3.NumberFormatException
    4.InputMismatchException
    5.ArrayIndexOutOfBoundsException
    6.StringIndexOutOfBoundsException
    7.ClassNotFoundException
*/


import java.util.*;

class ArithmeticException
{
		void setArithmetic(int a,int b)
		{
			int c;
			try{
				c=a/b;
				System.out.printf("Division is %d\n",c);
			}
			catch(Exception ex)
			{
				System.out.println("Error is:" +ex);
			}
		}
	
}

class NullPointerException
{
	void setNullpointer()
	{
		try{
			String str = null;
			System.out.println(str.length());
		}
		catch(Exception ex)
		{
			System.out.println("Error is:" +ex);
		}
	}
	
}

class NumberFormatException
{
	void setNumberFormat(String input)
	{
		try{
			int no=Integer.parseInt(input);
			System.out.println("Converted Number:" +no);
		}
		
		catch(Exception ex)
		{
			System.out.println("Error is:" +ex);
		}
	}
	
}

class InputMismatchException
{
	void setInputMismatch()
	{
		Scanner viv=new Scanner(System.in);
		try{
			System.out.println("Enter a Integer");
			int no=viv.nextInt();
			System.out.println("You entered: " + no);
			
		}
		
		catch(Exception ex)
		{
			System.out.println("Error is:" +ex);
		}
	}
	
}

class ArrayIndexOutOfBoundsException
{
	void setArrayIndexOutOfBounds()
	{
		try{
			int[] arr = {1,2,3};
			System.out.println(arr[3]);
		}
		catch(Exception ex)
		{
			System.out.println("Error is:" +ex);
		}
	}
	
}

class StringIndexOutOfBoundsException
{
	void setStringIndexOutOfBounds()
	{
		try{
			String str="java";
			System.out.println(str.charAt(10));
		}
		catch(Exception ex)
		{
			System.out.println("Error is:" +ex);
		}
	}
}

class ClassNotFoundException
{
	void setClassNotFound()
	{
		try{
			Class.forName("Non Existent Class");
		}
		catch(Exception ex)
		{
			System.out.println("Error is:" +ex);
		}
	}
	
}


public class MenuDrive
{
	public static void main(String x[])
	{
		Scanner viv=new Scanner(System.in);
		System.out.println("1.ArithmeticException");
		System.out.println("2.NullPointerException");
		System.out.println("3.NumberFormatException");
		System.out.println("4.InputMismatchException");
		System.out.println("5.ArrayIndexOutOfBoundsException");
		System.out.println("6.StringIndexOutOfBoundsException");
		System.out.println("7.ClassNotFoundException");
		
		System.out.println("Enter your Choice");
		int choice=viv.nextInt();
		
		switch(choice)
		{
			case 1:
			{
				System.out.println("Enter the Two Values");
				int a=viv.nextInt();
				int b=viv.nextInt();
				ArithmeticException ar= new ArithmeticException();
				ar.setArithmetic(a,b);
				break;
			}
			case 2:
			{
				NullPointerException nu=new NullPointerException();
				nu.setNullpointer();
				break;
			}
			case 3:
			{
				System.out.println("Enter a Number String:");
				String input=viv.next();
				NumberFormatException nf=new NumberFormatException();
				nf.setNumberFormat(input);
				break;
			}	
			case 4:
			{
				InputMismatchException im=new InputMismatchException();
				im.setInputMismatch();
				break;
			}	
			case 5:
			{
				ArrayIndexOutOfBoundsException ai=new ArrayIndexOutOfBoundsException();
				ai.setArrayIndexOutOfBounds();
				break;
			}	
			case 6:
			{
				StringIndexOutOfBoundsException si=new StringIndexOutOfBoundsException();
				si.setStringIndexOutOfBounds();
				break;
			}	
			case 7:
			{
				ClassNotFoundException cn=new ClassNotFoundException();
				cn.setClassNotFound();
				break;
			}
			default:
				System.out.println("Wrong Choice");
		}
	}
}
