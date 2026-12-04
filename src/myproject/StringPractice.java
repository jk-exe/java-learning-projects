package myproject;

public class StringPractice {
	public static void main(String args[]) {
		String s = "jai";
		String s2 = new String("jai");
		System.out.println(s);
		System.out.println(s2);
		StringBuilder sb = new StringBuilder("Hello");

		sb.append(" Java");
		sb.append(" Programming");

		System.out.println(sb);
	}

}
