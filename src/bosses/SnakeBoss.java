package bosses;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Player;
import main.GamePanel;

public class SnakeBoss  extends Boss{
	private BufferedImage snakeIdle, snakeAttacking, snakeHit;
	private int dir, midPt, damageTimer, attackCooldown;
	private String strDirection;
	private SnakeBoss num2;
	private Player p;
	private boolean idle = true;
	private int w, h, fX, fY;

	
	public SnakeBoss(GamePanel gp, int dir) {
		this.gp = gp;
		this.dir=dir;//0 means on right, 1 means on left
		scale = 200;w=100;h=200;
		if(dir==0) {
			x = 1280-scale-scale/4 - w/2; 
			fX = x-100;
		}
		else {
			x = 0 + scale/4 +w/2;
			fX=x+100;
		}
		
		y = gp.getPlayer().getFloor()+gp.getPlayer().getScale()-scale;
		fY=y+100;
		strDirection = "S";
		health = 250;
		maxHealth = 250;
		damage = 15;
		counter=0;
		damageTimer=0;
		p = gp.getPlayer();
		midPt = x + w/2; 
		getSnowmanImages();
		//flips images other way if facing other way
		if(dir==1) {
			//CITATION https://stackoverflow.com/questions/9558981/flip-image-with-graphics2d
			AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
			tx.translate(-snakeIdle.getWidth(null), 0);
			AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			snakeIdle = op.filter(snakeIdle, null);
			tx.translate(-snakeAttacking.getWidth(null), 0);
			snakeAttacking = op.filter(snakeAttacking, null);
			tx.translate(-snakeHit.getWidth(null), 0);
			snakeHit = op.filter(snakeHit, null);
		}
		
		
	}
	
	public void getSnowmanImages() {
		try {
			//renders all images
			snakeIdle = ImageIO.read(getClass().getResourceAsStream("/stage3/SnakeBoss.png"));
			snakeAttacking = ImageIO.read(getClass().getResourceAsStream("/stage3/SnakeBossA.png"));
			snakeHit = ImageIO.read(getClass().getResourceAsStream("/stage3/SnakeBossH.png"));
	
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	

	public void draw(Graphics2D g2) {
		BufferedImage image = null;
		//animates when boss is hit
		if(gp.isBossHit() && damageTimer<5) {
			image = snakeHit;
			damageTimer++;
		}else {
			if(idle)
				image = snakeIdle;
			else
				image = snakeAttacking;
			damageTimer=0;
			gp.setBossHit(false);
		}
		if(idle)
			g2.drawImage(image, x, y, scale, scale, null);
		else
			g2.drawImage(image, fX, y, scale, scale, null);
		
		drawHealth(g2);
		
	}
	
	public void drawHealth(Graphics2D g2) {
		g2.setColor(Color.black);
		g2.fillRect(1280-215, 5+35*dir, 210, 30);
		g2.setColor(Color.red);
		g2.fillRect(1280-210+(200-health*200/maxHealth), 10+35*dir, health*200/maxHealth, 20);
	}


	public void update() {
		// TODO Auto-generated method stub
		if(Math.abs(p.getX()+87 - midPt)<300) {
			idle=false;
			hit = new int[] {fX,fY,h,w};
		}else {
			idle=true;
			hit = new int[] {x+scale/4,y,w,h};
//			hit = new int[] {x,y,scale,scale};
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
