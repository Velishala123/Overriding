package com.Override.com;

import java.util.Scanner;

public class Cube {
	
	
	public void calculateVolume() {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a side: ");
		int side=sc.nextInt();
		
		double volume=side*side*side;
		System.out.println("volume of cube is :"+volume);
		System.out.println("**************************");
		
		
	}

}
