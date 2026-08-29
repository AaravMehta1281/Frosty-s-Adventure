package entity;

import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Fireball extends Attack{

	private BufferedImage fB;
	private Enemy e; private Player p; GamePanel gp;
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
	
	public Fireball(Enemy e, Player p, GamePanel gp) {
		super();
		this.e=e; this.p=p; this.gp=gp;
		speed = 10;
		damage=10;
		fire = false;
	}
	
	public void reset() {
		x = e.getX(); y=e.getY();
		fire=true;
		try {
			fB = ImageIO.read(getClass().getResourceAsStream("/generalAttacks/Fireball.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(e.getFireDir()==0) {
			//CITATION https://stackoverflow.com/questions/9558981/flip-image-with-graphics2d
			AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
			tx.translate(-fB.getWidth(null), 0);
			AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			fB = op.filter(fB, null);
			dir=0;
		}else {
			dir=1;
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
		hit = new int[] {x+50, y+25, 50, 28};
	}

	@Override
	public void draw(Graphics2D g2) {
		// TODO Auto-generated method stub
		g2.drawImage(fB, x, y, 100, 100, null);
	}

	public BufferedImage getfB() {
		return fB;
	}

	public void setfB(BufferedImage fB) {
		this.fB = fB;
	}

	public Enemy getE() {
		return e;
	}

	public void setE(Enemy e) {
		this.e = e;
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
