class Overload{
	     public void area(double r){
			 System.out.println("Area of circle="+(3.14*r*r));
		 }
		 public void area(double l,double b)
		 {
			 System.out.println("Area of rectangle="+(l*b));
		 }
		 public int area (int a)
		 {
			 System.out.println("Area of square ="+(a*a));
			 return(a*a);
		 }
}

class MethodOverloading{
	public static void main (String args[])
	{
		Overload o=new Overload();
		o.area(10.5,2.4);
		o.area(9.8);
		o.area(10);
	}
}