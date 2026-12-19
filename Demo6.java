package day3;
import java.util.*;
public class Demo6 {
	public static void main(String[] args) {
		Map<Integer,String> s=new HashMap<>();
		s.put(101,"Siva");
		s.put(102,"Anji");
		s.put(103,"Rahul");
		System.out.println(s.get(101));
		System.out.println(s.containsKey(102));
		System.out.println(s.containsValue("Rahul"));
		System.out.println(s.size());
		s.remove(103);
		System.out.println(s);
	}
}
