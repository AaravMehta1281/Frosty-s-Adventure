package attacks;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import entity.Attack;
import main.GamePanel;

public class CactusAttack extends Attack{
	private BufferedImage cactus, burrow;
	private int scale, counter;
	private GamePanel gp;
	public CactusAttack(GamePanel gp) {
		this.gp = gp;
		scale=160;
		getImage();
		reset();
		damage=8;
		throughMap=true;
	}
	
	public void reset() {
		x = 1280/2-80;
		y=720;
		counter=0;
		hit=new int[] {0,0,0,0};
	}
	public void getImage() {
		try {
			cactus = ImageIO.read(getClass().getResourceAsStream("/stage3/Cactus.png"));
			burrow = ImageIO.read(getClass().getResourceAsStream("/stage2/burrow.png"));
			
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void draw(Graphics2D g2) {
		if(counter<=120) 
			g2.drawImage(burrow, x, 620, scale, scale, null);
		g2.drawImage(cactus, x, y, scale, scale, null);
//		g2.setColor(Color.red);
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}
	
	public void update() {
		//UPDATE AS NECESSARY
		if(counter>60) {
			if(y>670-scale) {
				y-=5;
			}else if(counter>360){
				gp.setBossAttackCooldownChecker(0);
				gp.setBossAttacking(false);
				reset();
			}

		}
		counter++;
		hit=new int[] { x, y, scale, scale};


		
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
