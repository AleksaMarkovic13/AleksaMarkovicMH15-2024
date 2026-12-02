package geometry;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import java.util.Iterator;

import javax.swing.JFrame;
import javax.swing.JPanel;

public class Drawing extends JPanel {
	public static void main(String[]args) {
		Drawing drawing=new Drawing();
		
		JFrame frame=new JFrame();
		frame.setSize(800, 600);
		frame.setLocationRelativeTo(null);
		frame.setContentPane(drawing);
		frame.setVisible(true);
	}
	public void paint(Graphics g) {
		ArrayList<Shape> shapes=new ArrayList<Shape>();
		
		Point p=new Point(300,300);
		Line l=new Line(new Point(400,300),new Point(500,200));
		Pravougaonik r=new Pravougaonik(new Point(100,100),100,100);
		Circle c=new Circle(new Point(150,150),50);
		Donut d=new Donut(new Point(350,350),50,30);
		shapes.add(d);
		shapes.add(c);
		shapes.add(r);
		shapes.add(l);
		shapes.add(p);
		Line l2=new Line(new Point(100,100),new Point(250,250));
		for(Shape s:shapes) {
			if(s instanceof Circle)
			s.draw(g);
		}
		
		for(Shape s:shapes) {
			if(s instanceof Circle ||s instanceof Pravougaonik)
			s.draw(g);
		}
		shapes.get(1).draw(g);
		shapes.remove(1);
		shapes.get(1).draw(g);
		shapes.get(3).draw(g);
		shapes.add(3,l2);
		shapes.get(3).draw(g);
		
	}
}
