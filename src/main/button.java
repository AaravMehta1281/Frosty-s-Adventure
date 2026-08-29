package main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import entity.Entity;

public class button extends Entity{
	
	private BufferedImage imageNorm, imagePressed;
	private boolean clickDown;
	int scaleW, scaleH, stageNum;
	
	public button(BufferedImage norm, BufferedImage pressed, int[] size, int level) {
		imageNorm=norm;
		imagePressed=pressed;
		hit=size;
		clickDown=false;
		scaleW=hit[2]+60;
		scaleH=hit[3]+60;
		stageNum=level;
	}
	
	public boolean pressedInside(int x, int y) {
		if(x>=hit[0]&&x<=hit[0]+hit[2]) {
			if(y>=hit[1]&&y<=hit[1]+hit[3]) {
				return true;
			}
		}
		return false;
	}

	@Override
	public void setHitbox(int x, int y, int w, int h) {
		// TODO Auto-generated method stub
		hit[0]=x;
		hit[1]=y;
		hit[2]=w;
		hit[3]=h;
	}

	@Override
	public int[] getHitbox() {
		// TODO Auto-generated method stub
		return hit;
	}

	@Override
	public void draw(Graphics2D g2) {
		// TODO Auto-generated method stub
		if(clickDown) {
			g2.drawImage(imagePressed, hit[0]-30, hit[1]-30, scaleW, scaleH, null);
		} else {
			g2.drawImage(imageNorm, hit[0]-30, hit[1]-30, scaleW, scaleH, null);
		}
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		
	}

	public boolean isClickDown() {
		return clickDown;
	}

	public void setClickDown(boolean clickDown) {
		this.clickDown = clickDown;
	}

	public int getStageNum() {
		return stageNum;
	}

	public void setStageNum(int stageNum) {
		this.stageNum = stageNum;
	}
	
}
