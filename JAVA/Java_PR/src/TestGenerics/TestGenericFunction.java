package TestGenerics;

public class TestGenericFunction {

	public static void main(String[] args) {
		System.out.println(data(23));
		System.out.println(data(1.23));
		System.out.println(data("Hello"));
		
		

	}
	
	static <T> T data(T a) {
		T b = a;
		return b;
		
	}

}
