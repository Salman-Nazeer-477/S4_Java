
class Rectangle{
	int length;
	int breadth;
	void getData(int l, int b){
		length = l;
		breadth = b;
	}
	int rectArea(){
		return length * breadth;
	}
}

class RectArea{
	public static void main(String[] args){
		Rectangle rect = new Rectangle();
		rect.getData(4, 5);
		System.out.println("Length of rectangle:" + rect.length);
		System.out.println("Breadth of rectangle:" + rect.breadth);
		System.out.println("Area of rectangle:" + rect.rectArea());
	}
}
