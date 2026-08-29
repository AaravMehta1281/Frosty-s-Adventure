package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class startScreen{

	private button start;
	private button demo;
	private BufferedImage bg, button, bClick;
	private BufferedImage title;
	private GamePanel gp;
	
	public startScreen(GamePanel gPee) {
		this.gp=gPee;
		demo=new button(null, null, new int[] {0,0,0,0},8);
		try {
			bg=ImageIO.read(getClass().getResourceAsStream("/UI/FINAL TITLE SCREEN.png"));
			button=ImageIO.read(getClass().getResourceAsStream("/UI/startReg.png"));
			bClick=ImageIO.read(getClass().getResourceAsStream("/UI/startPressed.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		start=new button(button, bClick, new int[] {640-100,360+25,200,300},9); //CHANGE ARRAY TO CONTAIN ACTUAL VALUES
		gp.setBg(bg);
		
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(bg, 0, 0, 1280, 720, null);
//		g2.drawImage(title, 100, 100, 500, 200, null); //CHANGE 4 INNER VALUES BASED ON IMAGE SIZE
//		g2.setColor(Color.white);
//		g2.fillRect(100, 100,200,200);
		start.draw(g2);
		demo.draw(g2);
	}
	
	public button getStart() {
		return start;
	}

	public void setStart(button start) {
		this.start = start;
	}

	public button getDemo() {
		return demo;
	}

	public void setDemo(button demo) {
		this.demo = demo;
	}

	public BufferedImage getBg() {
		return bg;
	}

	public void setBg(BufferedImage bg) {
		this.bg = bg;
	}

	public BufferedImage getTitle() {
		return title;
	}

	public void setTitle(BufferedImage title) {
		this.title = title;
	}
	

	
	
}
