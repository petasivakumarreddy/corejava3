package day3;
interface Animals{
	void sound();
	void eat();
}
class Lion implements Animals{
	public void sound() {
		System.out.println("lion roar");
	}
	public void eat() {
		System.out.println("lion eats goat");
	}
}
public class Demo1 {
	public static void main(String[] args) {
		Lion l=new Lion();
		l.sound();
		l.eat();
	}

}
