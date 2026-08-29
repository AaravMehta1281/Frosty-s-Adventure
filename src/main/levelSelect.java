package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class levelSelect{ // so that mouse listeners work

	private button back;
	private button s1, s2, s3, s4, s5;
	private button[] buttons;
	private BufferedImage bg;
	private BufferedImage text;
	private BufferedImage blurb;

	public levelSelect() {
		getImages();
		buttons = new button[] { s1, s2, s3, s4, s5, back};
		try {
			bg=ImageIO.read(getClass().getResourceAsStream("/UI/levelSelectBg.jpg"));
			text=ImageIO.read(getClass().getResourceAsStream("/UI/levelSelectText.png"));
			blurb=ImageIO.read(getClass().getResourceAsStream("/UI/levelSelectBlurb.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	
	public void draw(Graphics2D g2) {
		g2.drawImage(bg, 0, 0, 1280, 720, null);
		g2.drawImage(text, 150, 50, 300, 75, null);
		g2.drawImage(blurb, 880, 0, 400, 720, null);
		for(int i=0; i<buttons.length; i++) {
			buttons[i].draw(g2);
		}
	}
	
	public void getImages() {
		BufferedImage b1=null,b2=null,l11=null,l12=null,l21=null,l22=null,l31=null,l32=null,l41=null,l42=null,l51=null,l52=null;
		try {
			b1=ImageIO.read(getClass().getResourceAsStream("/Buttons/backReg.png"));
			b2=ImageIO.read(getClass().getResourceAsStream("/Buttons/backClick.png"));
			l11=ImageIO.read(getClass().getResourceAsStream("/Buttons/1reg.png"));
			l12=ImageIO.read(getClass().getResourceAsStream("/Buttons/1click.png"));
			l21=ImageIO.read(getClass().getResourceAsStream("/Buttons/2reg.png"));
			l22=ImageIO.read(getClass().getResourceAsStream("/Buttons/2click.png"));
			l31=ImageIO.read(getClass().getResourceAsStream("/Buttons/3reg.png"));
			l32=ImageIO.read(getClass().getResourceAsStream("/Buttons/3click.png"));
			l41=ImageIO.read(getClass().getResourceAsStream("/Buttons/4reg.png"));
			l42=ImageIO.read(getClass().getResourceAsStream("/Buttons/4click.png"));
			l51=ImageIO.read(getClass().getResourceAsStream("/Buttons/5reg.png"));
			l52=ImageIO.read(getClass().getResourceAsStream("/Buttons/5click.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		back = new button(b1, b2, new int[] { 320, 280, 90, 90 }, 0);
		s1 = new button(l11, l12, new int[] { 420, 280, 90, 90 }, 1);
		s2 = new button(l21, l22, new int[] { 520, 280, 90, 90 }, 2);
		s3 = new button(l31, l32, new int[] { 320, 380, 90, 90, }, 3);
		s4 = new button(l41, l42, new int[] { 420, 380, 90, 90 }, 4);
		s5 = new button(l51, l52, new int[] { 520, 380, 90, 90 }, 5);
	}

	public button getBack() {
		return back;
	}

	public void setBack(button back) {
		this.back = back;
	}

	public button getS1() {
		return s1;
	}

	public void setS1(button s1) {
		this.s1 = s1;
	}

	public button getS2() {
		return s2;
	}

	public void setS2(button s2) {
		this.s2 = s2;
	}

	public button getS3() {
		return s3;
	}

	public void setS3(button s3) {
		this.s3 = s3;
	}

	public button getS4() {
		return s4;
	}

	public void setS4(button s4) {
		this.s4 = s4;
	}

	public button getS5() {
		return s5;
	}

	public void setS5(button s5) {
		this.s5 = s5;
	}

	public button[] getButtons() {
		return buttons;
	}

	public void setButtons(button[] buttons) {
		this.buttons = buttons;
	}

	public BufferedImage getBg() {
		return bg;
	}

	public void setBg(BufferedImage bg) {
		this.bg = bg;
	}

	public BufferedImage getText() {
		return text;
	}

	public void setText(BufferedImage text) {
		this.text = text;
	}
	
	
	
}
