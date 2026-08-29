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

public class Missile extends Attack{
	private BufferedImage missile, crosshair;
	private int dir;
	private GamePanel gp;
	public Missile(GamePanel gp) {
		this.gp = gp;
//		hit = new int[] {0, 0, 0, 0};
		reset();
		speed=12;
		damage=7;
		throughMap=true;

	}
	public void reset() {
		dir=(int)(Math.random()*2); //dir = 0 or 1, 1=right moving 0 = left moving
		if(dir==1) {
			x=0;
		} else {
			x=1280;
		}
		y = gp.getPlayer().getY()+85-60;
		try {
			missile = ImageIO.read(getClass().getResourceAsStream("/generalAttacks/Rocket.png"));
			crosshair = ImageIO.read(getClass().getResourceAsStream("/generalAttacks/crosshair.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		if(dir==0) {
			//CITATION https://stackoverflow.com/questions/9558981/flip-image-with-graphics2d
			AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
			tx.translate(-missile.getWidth(null), 0);
			AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			missile = op.filter(missile, null);
		}

	}
	public void draw(Graphics2D g2) {
		g2.drawImage(missile, x, y, 120, 120, null);
		g2.drawImage(crosshair, gp.getPlayer().getX()+87-25, gp.getPlayer().getY()+85-25, 50, 50, null);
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
			hit=new int[] {x+45,y+45,60,30};
		} 
		else {
			x-=speed;
			if(x<=-80) {
				gp.setAttackCooldownChecker(0);
				gp.setAttacking(false);
				reset();
			}
			hit=new int[] {x+15,y+45,60,30};
		}
		if(Math.abs((x+75)-(gp.getPlayer().getX()+87))<200) {
			
		}
		else if(Math.abs((y+60)-(gp.getPlayer().getY()+85))<10) {
			y = gp.getPlayer().getY()+85-60;
			
		}
		else if(y+60<gp.getPlayer().getY()+85) {
			y+=8;
		}
		else if(y+60>gp.getPlayer().getY()+85) {	
			y-=8;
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
