package TestInnerClasses;

public class TestAnonymousInnerClass {

	public static void main(String[] args) {
		Outer4 obj = new Outer4() {

			@Override
			void greet() {
				System.out.println("Hello");
				
			}
			
		};
		obj.greet();

	}

}

abstract class Outer4{ //abstract class
	abstract void greet();
}


