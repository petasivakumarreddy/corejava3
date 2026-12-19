package day3;
import java.util.*;
public class Demo5 {
	public static void main(String[] args) {
		Set<String> name=new HashSet<>();
		name.add("Dog");
		name.add("Cat");
		name.add("Pig");
		System.out.println(name);
		System.out.println(name.contains("Dog"));
		name.remove("Dog");
		System.out.println(name);
		System.out.println(name.isEmpty());
		name.clear();
		System.out.println(name);
	}

}
