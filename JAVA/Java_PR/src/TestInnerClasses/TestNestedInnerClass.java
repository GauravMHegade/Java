package TestInnerClasses;

public class TestNestedInnerClass {

	public static void main(String[] args) {
		Outer.Inner in = new Outer().new Inner();
		in.displayData();

	}

}


//this one is the basic type of nested inner class
class Outer {
	int outerData = 23;

	class Inner {

		void displayData() {
			System.out.println(outerData);
		}
	}
}
