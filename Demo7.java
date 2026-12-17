package svpcet;
class Demo1{
	private String name;
	private int age;
	private int rollno;
	Demo1(String name,int age,int rollno) {
		this.name=name;
		this.age=age;
		this.rollno=rollno;
	}
	String getName() {
		return name;
	}
	int getAge() {
		return age;
	}
	int getRollno() {
		return rollno;
	}
	
}

public class Demo7 {
	public static void main(String[] args) {
		Demo1 d=new Demo1();
		String f=d.getName();
		int a=d.getAge();
		int b=d.getRollno();
		System.out.println(f);
		System.out.println(a);
		System.out.println(b);
	}

}
