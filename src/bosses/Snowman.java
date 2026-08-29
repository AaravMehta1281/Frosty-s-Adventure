package bosses;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;

public class Snowman extends Boss{
	
	private BufferedImage snowman, snowmanL, snowmanR, snowmanHitL, snowmanHitR, snowmanHit;
	private int dir, damageTimer;
	private String strDirection;

	
	public Snowman(GamePanel gp) {
		this.gp = gp;
		scale = 200;
		x = 1080-scale/4;; y = gp.getPlayer().getFloor()+gp.getPlayer().getScale()-scale;
		strDirection = "S";
		health = 500;
		maxHealth = 500;
		damage = 15;
		speed = 8;
		counter = 0;
		dir=0;//0 means moving left, 1 means moving right
		counter=0;
		damageTimer=0;
		getSnowmanImages();
		
		
	}
	
	public void getSnowmanImages() {
		try {
			//renders all images
			snowman = ImageIO.read(getClass().getResourceAsStream("/stage1/snowman.png"));
			snowmanL = ImageIO.read(getClass().getResourceAsStream("/stage1/snowmanL.png"));
			snowmanR = ImageIO.read(getClass().getResourceAsStream("/stage1/snowmanR.png"));
			snowmanHit = ImageIO.read(getClass().getResourceAsStream("/stage1/snowmanHitIdle.png"));
			snowmanHitR = ImageIO.read(getClass().getResourceAsStream("/stage1/snowmanHitR.png"));
			snowmanHitL = ImageIO.read(getClass().getResourceAsStream("/stage1/snowmanHitL.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	

	public void draw(Graphics2D g2) {
		BufferedImage image = null;
		switch(strDirection) {
		case "S":
			if(gp.isBossHit() && damageTimer<5) {
				image = snowmanHit;
				damageTimer++;
			}else {
				image = snowman;
				damageTimer=0;
				gp.setBossHit(false);
			}
			break;
		case "L":
			if(gp.isBossHit() && damageTimer<5) {
				image = snowmanHitL;
				damageTimer++;
			}else {
				image = snowmanL;
				damageTimer=0;
				gp.setBossHit(false);
			}
			break;
		case "R":
			if(gp.isBossHit() && damageTimer<5) {
				image = snowmanHitR;
				damageTimer++;
			}else {
				image = snowmanR;
				damageTimer=0;
				gp.setBossHit(false);
			}
			break;
		}
		g2.drawImage(image, x, y, scale, scale, null);
		drawHealth(g2);
//		g2.setColor(Color.RED);
//		g2.setStroke(new BasicStroke(4));
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
		
	}


	public void update() {
		// TODO Auto-generated method stub
//		System.out.println(strDirection);
		counter=gp.getBossCounter();
		if(counter%420==419) {
//			System.out.println("fwuihrihueg");
			run=true;
			if(x+scale/2>640) {
				dir=0;
				strDirection = "L";
			}
			else {
				dir=1;
				strDirection = "R";
			}
		}

		if(run) {
			if(dir==0) {
				x-=speed;
				if(x+scale/2<=200) {
					x=200-scale/2;
					gp.setBossCounter(0);
					run=false;
					strDirection = "S";
				}
			}
			else {
				x+=speed;
				if(x+scale/2>=1080) {
					x=1080-scale/2;
					gp.setBossCounter(0);
					run=false;
					strDirection = "S";
				}
			}
			hit = new int[] {x+scale/3,y+scale/8,scale/3,3*scale/4};
		}
		if(counter>4)
			hit = new int[] {x+scale/3,y+scale/8+10,scale/3,3*scale/4};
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
