package main;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

public class mousey extends MouseAdapter{

	public int x=-3000; int y=-3000;
	boolean released=false, clicked=false;
	public void mousePressed(MouseEvent m) {
		System.out.println("clicked");
		x=m.getX();
		y=m.getY();
		released=false;
		clicked=true;
	}
	
	public void mouseReleased(MouseEvent m) {
		released=true;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public boolean isReleased() {
		return released;
	}

	public void setReleased(boolean released) {
		this.released = released;
	}

	public boolean isClicked() {
		return clicked;
	}

	public void setClicked(boolean clicked) {
		this.clicked = clicked;
	}
	
	
}
