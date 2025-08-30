package com.Override.com;

public class Rectangle extends Figure {
	public Rectangle(double c,double d) {
		super(c,d);
	}
	public double area() {
		System.out.println("area of rectangle: ");
		return a*b;
	}

}
