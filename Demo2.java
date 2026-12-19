package day3;
interface Calculator{
	double add(double a,double b);
	double sub(double a,double b);
}
class add implements Calculator{
	public double add(double a,double b) {
		System.out.println(a+b);
		return;
	}
	public double sub(double a,double b) {
		System.out.println(a-b);
		return 0; 
	}
}
public class Demo2 {
	public static void main(String[] args) {
		Calculator c=new Add();
		c.add(10,20);
		c.sub(20,10);
	}

}
