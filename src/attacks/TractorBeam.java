package attacks;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import bosses.UFO;
import entity.Attack;
import main.GamePanel;

public class TractorBeam extends Attack{
	private UFO ufo;
	private BufferedImage beam;
	private int h, counter;
	private GamePanel gp;
	public TractorBeam(GamePanel gp, UFO u) {
		this.gp = gp; ufo = u;
//		hit = new int[] {0, 0, 0, 0};
		x=ufo.getX();
		y = ufo.getY() + ufo.getScale();
		speed=u.getSpeed();
		damage=7;
		throughMap=true;
		h=300;
		try {
			beam = ImageIO.read(getClass().getResourceAsStream("/stage5/Beam.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	public void reset() {
		x=ufo.getX();
		y = ufo.getY() + ufo.getScale();
		ufo.setStrDirection("L");

	}
	public void draw(Graphics2D g2) {
		if(counter<45) {
			g2.setColor(Color.red);
			g2.fillRect(hit[0], hit[1], hit[2], 10);
		}
		else
			g2.drawImage(beam, x, y, 200, h, null);
	}
	
	public void update() {
		//UPDATE AS NECESSARY
		if(counter==1) {
			reset();
		}
		if(ufo.getDir()==1 && ufo.isRun()) {
			x+=speed;
		} 
		else if(ufo.isRun()){
			x-=speed;
		}
		if(counter>150) {
			gp.setBossAttackCooldownChecker(0);
			gp.setBossAttacking(false);
			hit = new int[] {0,0,0,0};
			counter=0;
			ufo.setStrDirection("R");
		}
		counter++;
		hit = new int[] {x+47, y, 106, h};
		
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