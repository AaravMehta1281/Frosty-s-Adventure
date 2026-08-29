package attacks;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Attack;
import main.GamePanel;

public class SweepAttack extends Attack{
	private BufferedImage sweepAttack;
	private int dir;
	private GamePanel gp;
	public SweepAttack(GamePanel gp, BufferedImage i) {
		this.gp = gp;
		reset();
		speed=15;
		damage=4;
		throughMap=true;
		sweepAttack = i;
	}
	
	public void reset() {
		dir=(int)(Math.random()*2); //dir = 0 or 1, 1=right moving 0 = left moving
		if(dir==1) {
			x=-1280;
		} else {
			x=1280;
		}
		y=475;
	}
	
	public void draw(Graphics2D g2) {
		g2.drawImage(sweepAttack, x, y+40, 1280, 1280, null);
//		g2.setColor(Color.RED);
//		g2.setStroke(new BasicStroke(4));
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}
	
	public void update() {
		//UPDATE AS NECESSARY
		if(dir==1) {
			x+=speed;
			if(x>=1280) {
				gp.setAttackCooldownChecker(0);
				gp.setAttacking(false);
				reset();
			}
		} else {
			x-=speed;
			if(x<=-1280) {
				gp.setAttackCooldownChecker(0);
				gp.setAttacking(false);
				reset();
			}
		}
		hit=new int[] {x,y+170,1280,1280/8-90};
	}
	
	

	public BufferedImage getSweepAttack() {
		return sweepAttack;
	}

	public void setSweepAttack(BufferedImage sweepAttack) {
		this.sweepAttack = sweepAttack;
	}

	public int getDir() {
		return dir;
	}

	public void setDir(int dir) {
		this.dir = dir;
	}

	public GamePanel getGp() {
		return gp;
	}

	public void setGp(GamePanel gp) {
		this.gp = gp;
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



}
