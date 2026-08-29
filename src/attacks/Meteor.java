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



public class Meteor extends Attack{
	private BufferedImage meteor1, meteor2;
	private int dir, lastDir, counter;
	private GamePanel gp;
	private int count, damCounter;
	
	public Meteor(GamePanel gp, BufferedImage i, BufferedImage i2) {
		this.gp = gp;
		lastDir=1;
		meteor1 = i; meteor2=i2;
		reset();
		speed=15;
		damage=8;
		throughMap=true;
		hit=new int[] {0,0,0,0};
	}
	
//	public Meteor(GamePanel gp) {
//		this.gp = gp;
//		reset();
//		speed=15;
//		damage=10;
//		throughMap=true;
//	}
	
	public void reset() {
		dir=(int)(Math.random()*2); //dir = 0 or 1, 1=right moving 0 = left moving
		if(dir==0) {
			x = (int) (Math.random()*gp.getScreenLength()*.66);
		}
		else {
			x = (int) (Math.random()*gp.getScreenLength()*.66+gp.getScreenLength());
		}
		y=-60;
		counter=0;
		if(dir!=lastDir) {
			//CITATION https://stackoverflow.com/questions/9558981/flip-image-with-graphics2d
			AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
			tx.translate(-meteor1.getWidth(null), 0);
			AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			meteor1 = op.filter(meteor1, null);
			
			AffineTransform tx2 = AffineTransform.getScaleInstance(-1, 1);
			tx2.translate(-meteor2.getWidth(null), 0);
			AffineTransformOp op2 = new AffineTransformOp(tx2, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			meteor2 = op2.filter(meteor2, null);

		}
		lastDir=dir;
		damCounter=0;
//		System.out.println(dir + " " + x + " " + y);
	}
	
	public void draw(Graphics2D g2) {
		if(count%18<9) {
			g2.drawImage(meteor1, x, y+40, 160, 160, null);
		} else {
			g2.drawImage(meteor2, x, y+40, 160, 160, null);
		}

		

//		g2.setColor(Color.RED);
//		g2.setStroke(new BasicStroke(4));
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
		
	}

	public void update() {
		count++;
		if(counter>10) {
			if(dir==0) {
				x+=8;y+=12;
			}
			else {
				x-=8;y+=12;
			}
			if(y>=720) {
				gp.setBossAttackCooldownChecker(0);
				gp.setBossAttacking(false);
				reset();
			}
			if(this.touch(gp.getPlayer())) {
				if(damCounter>2) {
					gp.setBossAttackCooldownChecker(0);
					gp.setBossAttacking(false);
					reset();
				}
				damCounter++;

			}
			setHitbox(x+20, y+80, 120, 120);
		}
		counter++;
		
		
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