import java.util.*;
public class StringBuilders {
	public static void main(String [] args)
	{
		Scanner s=new Scanner(System.in);
		StringBuilder sb=new StringBuilder("Tony");
		System.out.println(sb);
		System.out.println(sb.charAt(0));
		sb.setCharAt(0, 'P');
		System.out.println(sb);
		sb.insert(0,'S');
		System.out.println(sb);
		sb.delete(0, 2);
		System.out.println(sb);
		sb.insert(0,'T');
		System.out.println(sb);
		sb.insert(2,'n');
		System.out.println(sb);
		sb.delete(2, 4);
		System.out.println(sb);
		StringBuilder sbb=new StringBuilder("H");
		sbb.append('e');
		sbb.append('l');
		sbb.append('l');
		sbb.append('o');
		System.out.println(sbb);
		System.out.println(sbb.length());
	}
}
