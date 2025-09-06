//using three methods:compareTo(),equals() and == operator
import java.util.*;
public class ComparingStrings {
	public static void main(String [] args)
	{
		Scanner s=new Scanner(System.in);
		String s1=s.nextLine();
		String s2=s.nextLine();
		if(s1.equals(s2))//if(s1.compareTo(s2)==0)
			System.out.println("Equal");
		else
			System.out.println("Not equal");
		System.out.println(s1==s2);
	}
}
