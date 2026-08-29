package attacks;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import bosses.UFO;
import entity.Attack;
import main.GamePanel;

public class QuickLaser extends Attack{
	private BufferedImage num1, num2, laser;
	private int scale, counter, lX, lY;
	private GamePanel gp;
	private UFO ufo;
	private boolean drawPoints, drawLasers;
	public QuickLaser(GamePanel gp, UFO u) {
		this.gp = gp; ufo=u;
		reset();
		damage=9;
		throughMap=true;
		
		try {
			num1 = ImageIO.read(getClass().getResourceAsStream("/stage5/redPoint.png"));
			num2 = ImageIO.read(getClass().getResourceAsStream("/stage5/greenPoint.png"));
			laser = ImageIO.read(getClass().getResourceAsStream("/stage5/InstaBeam.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public void reset() {
		x=ufo.getX()+ufo.getScale();
		y = ufo.getY() + ufo.getScale()/2;
		drawLasers=false; drawPoints=false;
		counter=0;
		hit=new int[] {0, 0, 0, 0};

	}
	public void draw(Graphics2D g2) {
		if(drawPoints) {
			if(counter<90)
				g2.drawImage(num1, x, y, 50, 50, null);
			else
				g2.drawImage(num2, x, y, 50, 50, null);
		}else if(drawLasers) {
			g2.drawImage(laser, lX, lY, 200, 720, null);
		}
	}
	
	public void update() {
		//UPDATE AS NECESSARY
//		System.out.println(counter);
		if(counter<151) {
			if(counter<120) {
				if(counter%30<5) {
					x=ufo.getX()+100-25;
					y = ufo.getY() - 55;
					drawPoints=true;
					drawLasers=false;
				}
				else {
					drawPoints=false;
				}

			}
			else if(counter>=120) {
				drawPoints=false;
				drawLasers=true;
				
			}
			if(counter==90) {
				lX=gp.getPlayer().getX()+85-90; lY=0;
				hit=new int[] {lX+90, lY, 19, 720};
			}
			counter++;

		}
		else {
			gp.setBossAttackCooldownChecker(0);
			gp.setBossAttacking(false);
			reset();
			
		}
		
		
		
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
