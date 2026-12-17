package svpcet;
class Animal{
	void run() {
		System.out.println("running");
	}
}
class Dog extends Animal{
	void bark() {
		System.out.println("barking");
	}
}
class cat extends Animal{
	void dance() {
		System.out.println("dancing");
	}
}

public class Demo6 {
	public static void main(String[] args) {
		Dog d=new Dog();
		d.run();
		d.bark();
		cat c=new cat();
		c.run();
		c.dance();
	}

}
