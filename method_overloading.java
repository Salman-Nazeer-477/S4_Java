class Calculator{
	int sum(int a, int b){
		return a + b;
	}
	int sum(int a, int b, int c){
		return a + b + c;
	}
	double sum(double a, double b){
		return a + b;
	}
}

class MethodOverload{
	public static void main(String[] args){
		Calculator calc = new Calculator();
		System.out.println("3 + 4 = " + calc.sum(3, 4));
		System.out.println("3 + 4 + 6 = " + calc.sum(3, 4, 6));
		System.out.println("3.14 + 2.76 = " + calc.sum(3.14, 2.76));
	}
}
