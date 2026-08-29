package attacks;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import bosses.NinjaBoss;
import entity.Attack;
import entity.Enemy;
import entity.Player;
import main.GamePanel;

public class Shuriken extends Attack{
	private BufferedImage s;
	private NinjaBoss n; private Player p; GamePanel gp;
	private boolean fire; //replaces enter keypress which is now detected in game panel
	private int counter=0, dir;
	private boolean hitP=false;

	@Override
	public void setHitbox(int x, int y, int w, int h) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int[] getHitbox() {
		// TODO Auto-generated method stub
		return hit;
	}
	
	public Shuriken(NinjaBoss n, Player p, GamePanel gp) {
		super();
		this.n=n; this.p=p; this.gp=gp;
		speed = 12;
		damage=10;
		fire = false;
	}
	
	public void reset() {
		x = n.getX(); y=n.getY() + 20;
		fire=true;
		try {
			s = ImageIO.read(getClass().getResourceAsStream("/stage4/Shuriken.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(p.getX()+87<x+50) {
			dir=0;//going left
			n.setStrDir("L");
		}
		else {
			dir=1;
			n.setStrDir("R");
		}
		counter=0;
		hitP=false;
	}
	
	public void update() {
		if(fire) {
			if(dir==0) {
				x-=speed;
			}else {
				x+=speed;
			}
			if(this.touch(p)) {
				p.setHealth(p.getHealth()-damage);
				fire=false;
				x=0;y=0;
				hitP=true;
			}
		}
		if(x>1280 || x<-100) {
			fire=false;
		}
		if(hitP && !p.isInvincible() && counter<5) {
			p.setDirection("Dam" + p.getLeftRight());
			counter++;
		}
		hit = new int[] {x, y, 50, 50};
	}

	@Override
	public void draw(Graphics2D g2) {
		// TODO Auto-generated method stub
		g2.drawImage(s, x, y, 50, 50, null);
//		g2.setColor(Color.red);
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}


	public boolean isFire() {
		return fire;
	}

	public void setFire(boolean fire) {
		this.fire = fire;
	}

	public Player getP() {
		return p;
	}

	public void setP(Player p) {
		this.p = p;
	}

	public GamePanel getGp() {
		return gp;
	}

	public void setGp(GamePanel gp) {
		this.gp = gp;
	}

	public int getCounter() {
		return counter;
	}

	public void setCounter(int counter) {
		this.counter = counter;
	}

	public boolean isHitP() {
		return hitP;
	}

	public void setHitP(boolean hitP) {
		this.hitP = hitP;
	}
	
}
