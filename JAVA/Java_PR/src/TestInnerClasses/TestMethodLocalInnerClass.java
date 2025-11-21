package TestInnerClasses;

public class TestMethodLocalInnerClass {

	public static void main(String[] args) {
		Outer2 ou2 = new Outer2();
		ou2.displayOuterData();

	}

}


class Outer2 {
	int outerData = 23;
	void displayOuterData() {
		System.out.println(outerData);
		
		class Inner2 {
			int innerData = 33;
			void displayInnerData() {
				System.out.println(innerData);
			}
		}
		
		Inner2 in2 = new Inner2();
		in2.displayInnerData();
		
		
	}

	
}