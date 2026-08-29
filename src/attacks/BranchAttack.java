package attacks;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Attack;
import main.GamePanel;

public class BranchAttack extends Attack{
	private BufferedImage branch;
	private int dir;
	private GamePanel gp;
	public BranchAttack(GamePanel gp) {
		this.gp = gp;
		reset();
		speed=15;
		damage=9;
		throughMap=true;
		try {
			branch = ImageIO.read(getClass().getResourceAsStream("/stage2/branch.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public void reset() {
		dir=(int)(Math.random()*2); //dir = 0 or 1, 1=right moving 0 = left moving
		if(dir==1) {
			x=-1280;
		} else {
			x=1280;
		}
		y=100;

	}
	public void draw(Graphics2D g2) {
		g2.drawImage(branch, x, y-650, 1280, 1000, null);
//		g2.setColor(Color.red);
//		g2.setStroke(new BasicStroke(4));
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}
	
	public void update() {
		//UPDATE AS NECESSARY
		if(dir==1) {
			x+=speed;
			if(x>=1280) {
				gp.setBossAttackCooldownChecker(0);
				gp.setBossAttacking(false);
				reset();
			}
		} else {
			x-=speed;
			if(x<=-1280) {
				gp.setBossAttackCooldownChecker(0);
				gp.setBossAttacking(false);
				reset();
			}
		}
		hit=new int[] {x,y+170,1280,1280/8-60};
		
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
