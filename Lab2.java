package edu.monmouth.shape;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Lab2 {

	public static void main(String[] args) {
		// verify 1 cmd line arg is present
		if (args.length != 1) {
			System.err.println("Usage: java edu.monmouth.shape.Lab2 Lab2output.txt");
			System.exit(1);
		}

		// redirect stdout & stderr to cmd line arg
		try {
			PrintStream ps = new PrintStream(new FileOutputStream(args[0]));
			System.setOut(ps);
			System.setErr(ps);
		} catch (FileNotFoundException e) {
			System.err.println("Unable to open " + args[0] + ": " + e.getMessage());
			System.exit(2);
		}

		Circle c1 = new Circle("c1", 100);
		Circle c2 = new Circle("c2", 2);
		Circle c3 = new Circle("c3", 30);
		Circle c4 = new Circle("c4", 408);
		Circle c5 = new Circle("c5", 5);
		Circle c6 = new Circle("c3", 5);
		Circle c7 = new Circle("c4", 8);
		Rectangle r1 = new Rectangle("r1", 10, 12);
		Rectangle r3 = new Rectangle("r3", 3, 3);
		Rectangle r4 = new Rectangle("r4", 4, 32);
		Rectangle r5 = new Rectangle("r5", 5, 1);
		Rectangle r0 = new Rectangle("r0", 10, 12);
		Rectangle r2 = new Rectangle("r2", 2, 20);

		// create List that houses Circle objects
		List<Circle> circles = new ArrayList<>();

		// insert Circle objects into List
		circles.add(c1);
		circles.add(c2);
		circles.add(c3);
		circles.add(c4);
		circles.add(c5);
		circles.add(c6);
		circles.add(c7);

		// iterate thru List 3 ways
		System.out.println("Circles - indexed for loop:");
		for (int i = 0; i < circles.size(); i++) {
			System.out.println(circles.get(i));
		}

		System.out.println("Circles - enhanced for loop:");
		for (Circle c : circles) {
			System.out.println(c);
		}

		System.out.println("Circles - Iterator:");
		Iterator<Circle> circleIt = circles.iterator();
		while (circleIt.hasNext()) {
			System.out.println(circleIt.next());
		}

		// sort List
		Collections.sort(circles);

		// iterate thru List verifying Circle objects are in ascending order
		System.out.println("Circles - sorted:");
		boolean circlesAscending = true;
		for (int i = 0; i < circles.size(); i++) {
			System.out.println(circles.get(i) + " area=" + circles.get(i).area());
			if (i > 0 && circles.get(i - 1).compareTo(circles.get(i)) > 0) {
				circlesAscending = false;
			}
		}
		System.out.println("Circles in ascending order: " + circlesAscending);

		// create List that houses Rectangle objects
		List<Rectangle> rectangles = new ArrayList<>();

		// insert Rectangle objects into List
		rectangles.add(r1);
		rectangles.add(r3);
		rectangles.add(r4);
		rectangles.add(r5);
		rectangles.add(r0);
		rectangles.add(r2);

		// iterate thru List 3 ways
		System.out.println("\nRectangles - indexed for loop:");
		for (int i = 0; i < rectangles.size(); i++) {
			System.out.println(rectangles.get(i));
		}

		System.out.println("Rectangles - enhanced for loop:");
		for (Rectangle r : rectangles) {
			System.out.println(r);
		}

		System.out.println("Rectangles - Iterator:");
		Iterator<Rectangle> rectIt = rectangles.iterator();
		while (rectIt.hasNext()) {
			System.out.println(rectIt.next());
		}

		// sort List
		Collections.sort(rectangles);

		// iterate thru List verifying Rectangle objects are in ascending order
		System.out.println("Rectangles - sorted:");
		boolean rectsAscending = true;
		for (int i = 0; i < rectangles.size(); i++) {
			System.out.println(rectangles.get(i) + " area=" + rectangles.get(i).area());
			if (i > 0 && rectangles.get(i - 1).compareTo(rectangles.get(i)) > 0) {
				rectsAscending = false;
			}
		}
		System.out.println("Rectangles in ascending order: " + rectsAscending);

		Circle findThisCircle = new Circle("cx", 98);
		Rectangle findThisRectangle = new Rectangle("r4", 4, 4);

		// search respective Lists using binary search algo 
		int circleIndex = Collections.binarySearch(circles, findThisCircle);
		int rectIndex = Collections.binarySearch(rectangles, findThisRectangle);

		// print if they are found
		System.out.println();
		if (circleIndex >= 0) {
			System.out.println(findThisCircle + " found at index " + circleIndex);
		} else {
			System.out.println(findThisCircle + " not found");
		}
		if (rectIndex >= 0) {
			System.out.println(findThisRectangle + " found at index " + rectIndex);
		} else {
			System.out.println(findThisRectangle + " not found");
		}
	}

}
