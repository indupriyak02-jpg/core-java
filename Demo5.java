package svpcet;
class Parent{
	int number=100;
	void display() {
		System.out.println("Parent");
	}
}
class Child extends Parent{
	int number=200;
	void stop() {
		
		System.out.println(super.number);
		super.display();
		
	}
}

public class Demo5 {
	public static void main(String[] args) {
		Child c=new Child();
		c.stop();
	}

}
