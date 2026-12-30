class Point{
	int x, y;
	Point(int x, int y){
		this.x = x;
		this.y = y;
	}
}

class Constructor{
	public static void main(String[] args){
		Point p1 = new Point(10, 20);
		System.out.println("P1(" + p1.x + ", " + p1.y + ")");
	}
}
