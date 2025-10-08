package com.example.Qs;

//Implement a simple class hierarchy — for example, Shape → Circle, Rectangle
public class Hirarchy {
	
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
 abstract class Shape{
	 abstract double area();
	 abstract void draw();
	 void display() {
		 System.out.println("this is a geometric shape.");
		 
	 }
	 
	 
	 
 }
 class Circle extends Shape {
	 double radius;
	 Circle (double radius){
		 this.radius = radius;
	 }
	 @Override
	 double area() {
		 return Math.PI*radius*radius;
	 }
	 @Override
	 void draw() {
		 System.out.println("Drawing a circle with radius" + radius);
	 }
	 
	 
	 
 }
 class Rectangle extends Shape {
	 double length, width;
	 Rectangle(double length,double width){
		 this.length = length;
		 this.width = width;
	 }
	 @Override
	 double area() {
		 return length*width;
	 }
	 @Override
	 void draw() {
		 System.out.println("drawing a rectange with length"+length+"and width" +width);
		 
		 
	 }
	 
 }

