package attacks;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Attack;
import main.GamePanel;

public class SpikyPlatform extends Attack{
	private BufferedImage spikes;
	private int rand, counter;
	private GamePanel gp;
	public SpikyPlatform(GamePanel gp) {
		this.gp = gp;
		reset();
		damage=6;
		throughMap=true;
	}
	
	public void reset() {
		try {
			spikes = ImageIO.read(getClass().getResourceAsStream("/stage2/spikes.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		rand=(int)(Math.random()*2); //dir = 0 or 1, 1=right moving 0 = left moving
		if(rand==0) {
			x=95;
		}
		else {
			x=968;
		}
		
		y=470;
		counter=0;
		hit=new int[] {0,0,0,0};
	}
	
	public void draw(Graphics2D g2) {
		
		if(counter<=30) {
			g2.setColor(Color.red);
			g2.fillRect(x+21, y+85, 175, 10);
		}else {
			g2.drawImage(spikes, x, y, 224, 224, null);
		}
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}
	
	public void update() {
		//UPDATE AS NECESSARY
		if(counter>60) {
			hit=new int[] { x+21, y+80, 175, 30};
			if(counter>150) {
				gp.setBossAttackCooldownChecker(0);
				gp.setBossAttacking(false);
				reset();
			}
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
