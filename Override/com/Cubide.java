package com.Override.com;

import java.util.Scanner;

public class Cubide extends Shape {
	
	public void calculateVolume() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter length: ");
		double length=sc.nextDouble();
		System.out.println("enter width: ");
		double width=sc.nextDouble();
		System.out.println("enter height: ");
		double height=sc.nextDouble();
		double volume=length*height*width;
		System.out.println("volume of cubide is : "+volume);
		sc.close();
		
	}

}
