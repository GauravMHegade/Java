package TestGenerics;

public class TestGeneicClass {

	public static void main(String[] args) {
		Add<Integer> a = new Add();
		a.set(10);
		System.out.println(a.get());
		Add<Double> b = new Add();
		b.set(10.324);
		System.out.println(a.get());
		Add<String> c = new Add();
		c.set("ajgdkas");
		System.out.println(a.get());
	}

}

class Add<T>{
	T a;
	void set(T a) {
		this.a = a;
	}
	
	T get() {
		return a;
	}
}