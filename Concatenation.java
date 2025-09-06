import java.util.*;
public class Concatenation {
public static void main(String [] args)
{
	Scanner s=new Scanner(System.in);
	String s1=s.nextLine();
	String s2=s.nextLine();
	String s3=s1+" "+s2;
	String s4=s1.concat(s2);
	System.out.println(s3);
	System.out.println(s4);
	System.out.println("Length of string is"+s3.length());
	for(int i=0;i<s4.length();i++)
	{
		System.out.print(s4.charAt(i)+" ");
	}
}
}
