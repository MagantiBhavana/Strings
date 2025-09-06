import java.util.*;
public class SubStrings {
	public static void main(String [] args)
	{
		Scanner s=new Scanner(System.in);
		String s1=s.nextLine();
		System.out.println(s1);
		String s2=s1.substring(3);
		System.out.println(s2);
		String s3=s2.substring(5,12);
		System.out.println(s3);
	}
}
