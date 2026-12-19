package day3;
import java.util.*;
public class Demo4 {
	public static void main(String[] args) {
		ArrayList<String> s=new ArrayList<>();
		s.add("Siva");
		s.add("Anji");
		s.add("Nani");
		s.add("Yashu");
		System.out.println("students"+s);
		System.out.println(s.get(0));
		s.set(2,"charan");
		System.out.println("students"+s);
		s.remove("Yashu");
		System.out.println("students"+s);
		System.out.println("size "+s.size());
		System.out.println("is Siva present "+s.contains("Siva"));
	}

}
