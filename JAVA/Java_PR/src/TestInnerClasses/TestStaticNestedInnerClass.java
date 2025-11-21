package TestInnerClasses;

public class TestStaticNestedInnerClass {

	public static void main(String[] args) {
		Outer3.Inner3 in = new Outer3.Inner3();

	}

}

class Outer3 {
	String outerData1 = "Data in Outer Class without static";
	static String outerData2 = "Data in Outer Class with static";

	static class Inner3 {
		String innerData = "Data in Inner Class";

		void display() {
//			System.out.println(outerData1);// gives error bcz static inner class can access only static members of outer class
			System.out.println(outerData2);
			System.out.println(innerData);
		}
	}
}