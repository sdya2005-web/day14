package day14;
import java.util.Scanner;
public class exceptinhandle {
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
		int n=0;
		try
		{
			n=sc.nextInt();
		}catch(Exception e)
		{
			System.out.println("invalid");
		}
		System.out.println(n);
	}

}
