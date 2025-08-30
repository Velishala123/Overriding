package com.Override.com;

public class Triangle extends Figure {
	public Triangle(double e,double f) {
		super(e,f);
			
		
	}
	public double area() {
		System.out.println("area of triangle: ");
		return 0.5*a*b;
	}

}
