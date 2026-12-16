class Fibonacci{
	public static void main(String[] args){
		int n = 5;
		int n0 = 0;
		int n1 = 1;
		int next = n0 + n1;
		System.out.println(next);
		for(int i = 1; i < n; i++){
			next = n0 + n1;
			System.out.println(next);
			n0 = n1;
			n1 = next;
		}
	}
}
