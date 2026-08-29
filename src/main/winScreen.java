package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class winScreen {

	private button next;
	private BufferedImage bg;
	private BufferedImage next1, next2;
	
	public winScreen() {
		try {
			next1=ImageIO.read(getClass().getResourceAsStream("/Buttons/nextNorm.png"));
			next2=ImageIO.read(getClass().getResourceAsStream("/Buttons/nextClicked.png"));
			bg=ImageIO.read(getClass().getResourceAsStream("/levels/Win.jpg"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		next=new button(next2,next1, new int[]{535,540,200,150}, 9); //level select
		//bg=new image
		//text=new image
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(bg, 0, 0, 1280, 720, null);
		g2.setColor(Color.MAGENTA);
		g2.drawRect(500, 500, 20, 20);
		next.draw(g2);
	}

	public button getNext() {
		return next;
	}

	public void setNext(button next) {
		this.next = next;
	}

	public BufferedImage getBg() {
		return bg;
	}

	public void setBg(BufferedImage bg) {
		this.bg = bg;
	}
	
	
}
