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

public class FallAttack extends Attack{
	private BufferedImage sprite;
	private int dir, numObj;
	private GamePanel gp;
	private int vertVelo, terminalVelo, acc, counter=0;
	public FallAttack(GamePanel gp, BufferedImage image, int x, int numObj) {
		this.gp = gp;
		reset();
		this.x=x; this.y=0; this.numObj=numObj;
		speed=12;
		damage=12;
		throughMap=false;
		sprite = image;


	}
	public void reset() {
		vertVelo = 0; terminalVelo = 16; acc=1;

	}
	public void draw(Graphics2D g2) {
		g2.drawImage(sprite, x, y, 80, 80, null);	
//		g2.setColor(Color.RED);
//		g2.setStroke(new BasicStroke(4));
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}
	
	public void update() {
		//UPDATE AS NECESSARY
		counter++;
		
		if(counter%3==0) {
			vertVelo+=acc; acc+=1;
		}
		y+=Math.min(terminalVelo, vertVelo);
		x+=dir*5;
//		if(y<=0) {
//			System.out.println("fhuiwh");
//			gp.setAttackCooldownChecker(0);
//			gp.setAttacking(false);
//			reset();
//		}
		hit=new int[] {x+25,y,30,80};
		
		
	}
	
	public BufferedImage getSprite() {
		return sprite;
	}
	public void setSprite(BufferedImage sprite) {
		this.sprite = sprite;
	}
	public int getDir() {
		return dir;
	}
	public void setDir(int dir) {
		this.dir = dir;
	}
	public int getNumObj() {
		return numObj;
	}
	public void setNumObj(int numObj) {
		this.numObj = numObj;
	}
	public GamePanel getGp() {
		return gp;
	}
	public void setGp(GamePanel gp) {
		this.gp = gp;
	}
	public int getVertVelo() {
		return vertVelo;
	}
	public void setVertVelo(int vertVelo) {
		this.vertVelo = vertVelo;
	}
	public int getTerminalVelo() {
		return terminalVelo;
	}
	public void setTerminalVelo(int terminalVelo) {
		this.terminalVelo = terminalVelo;
	}
	public int getAcc() {
		return acc;
	}
	public void setAcc(int acc) {
		this.acc = acc;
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