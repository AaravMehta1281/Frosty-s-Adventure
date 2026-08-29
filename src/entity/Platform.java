package entity;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

public class Platform extends mapElement{
	
	private BufferedImage image;
	
	public Platform(int x, int y, int scale, BufferedImage plat) {
		
		//6 pixels, then plat, then 8 pixels; 20 pixels from top on 64 x 64
		this.x=x;this.y=y;
		this.scale=scale; w=50*scale/64; h=30;
		image=plat;
		hit = new int[] {x+6*scale/64, y+20*scale/64, w, h};
	}
	
	public void update() {
		
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(image, x, y, scale, scale, null); //FIX HITBOXES AND LOCATIONS
	}

	@Override
	public void setHitbox(int x, int y, int w, int h) {
		hit = new int[] {x, y, w, h};
		
	}

	@Override
	public int[] getHitbox() {
		// TODO Auto-generated method stub
		return hit;
	}

}