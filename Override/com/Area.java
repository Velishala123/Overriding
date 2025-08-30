package com.Override.com;

public class Area {

	public static void main(String[] args) {
		Figure F=new Figure(4,9);
		System.out.println(F.area());
		Rectangle R=new Rectangle(4,9);
		System.out.println(R.area());
		Triangle T=new Triangle(10,9);
		System.out.println(T.area());
		F=R;
		System.out.println(F.area());
		

	}

}
