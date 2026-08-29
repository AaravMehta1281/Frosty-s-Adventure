package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class deathAnim {
	private button contin; //level select
	private button exit; //start
	private button[] buttons;
	private BufferedImage bg;
	private BufferedImage next1, next2, exit1, exit2;
	
	public deathAnim() {
		try {
			next1=ImageIO.read(getClass().getResourceAsStream("/Buttons/nextNorm.png"));
			next2=ImageIO.read(getClass().getResourceAsStream("/Buttons/nextClicked.png"));
			exit1=ImageIO.read(getClass().getResourceAsStream("/Buttons/exitNorm.png"));
			exit2=ImageIO.read(getClass().getResourceAsStream("/Buttons/exitClicked.png"));
			bg=ImageIO.read(getClass().getResourceAsStream("/levels/gameOver.jpg"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		exit=new button(exit2, exit1, new int[] {50,300,200,150}, 0); //start screen
		contin=new button(next2,next1, new int[]{1020,300,200,150}, 9); //level select
		buttons=new button[] {exit, contin};
//		try {
//			bg=ImageIO.read(getClass().getResourceAsStream("/UI/deathBg.jpg"));
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		//text=new image
		
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(bg, 0, 0, 1280, 720, null);
		exit.draw(g2);
		contin.draw(g2);
	}
	
	public button getContin() {
		return contin;
	}
	
	public void setContin(button contin) {
		this.contin = contin;
	}
	
	public button getExit() {
		return exit;
	}
	
	public void setExit(button exit) {
		this.exit = exit;
	}
	
	public BufferedImage getBg() {
		return bg;
	}
	
	public void setBg(BufferedImage bg) {
		this.bg = bg;
	}
	
	public button[] getButtons() {
		return buttons;
	}
	
	public void setButtons(button[] buttons) {
		this.buttons = buttons;
	}



}
