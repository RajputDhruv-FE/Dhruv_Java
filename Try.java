

public class Try{
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("HELLO");
		sb.append("WORLD");
		sb.insert(5, "java");
		sb.replace(2, 7, "XX");
		sb.delete(8, 10);
		System.err.println(sb);

	}
}