package bosses;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;

public class UFO extends Boss{
	
	private BufferedImage UFO, UFOLaser, UFOHit;
	private int dir, damageTimer;
	private String strDirection;

	
	public UFO(GamePanel gp) {
		this.gp = gp;
		scale = 200;
		x = 1080-scale/4; y = 100;
		strDirection = "R";
		health = 350;
		maxHealth = 350;
		damage = 15;
		speed = 8;
		counter = 0;
		dir=0;//0 means moving left, 1 means moving right
		counter=0;
		damageTimer=0;
		getUFOImages();
		
		
	}
	
	public void getUFOImages() {
		try {
			//renders all images
			UFO = ImageIO.read(getClass().getResourceAsStream("/stage5/UFO.png"));
			UFOLaser = ImageIO.read(getClass().getResourceAsStream("/stage5/UFO with beam.png"));
			UFOHit = ImageIO.read(getClass().getResourceAsStream("/stage5/UFOHit.png"));

			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	

	public void draw(Graphics2D g2) {
		BufferedImage image = null;
		if(strDirection.equals("R")) {
			if(gp.isBossHit() && damageTimer<5) {
				image = UFOHit;
				damageTimer++;
			}else {
				image = UFO;
				damageTimer=0;
				gp.setBossHit(false);
			}
		}
		else {
			image = UFOLaser;
		}
		g2.drawImage(image, x, y, scale, scale, null);
		drawHealth(g2);
//		g2.setColor(Color.RED);
//		g2.setStroke(new BasicStroke(4));
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
		
	}


	public void update() {
		counter=gp.getBossCounter();
		if(counter%240==239) {
//			System.out.println("fwuihrihueg");
			run=true;
			if(x+scale/2>640) {
				dir=0;
			}
			else {
				dir=1;
			}
		}

		if(run) {
			if(dir==0) {
				x-=speed;
				if(x+scale/2<=200) {
					x=200-scale/2;
					gp.setBossCounter(0);
					run=false;
				}
			}
			else {
				x+=speed;
				if(x+scale/2>=1080) {
					x=1080-scale/2;
					gp.setBossCounter(0);
					run=false;
				}
			}
		}
//		if(counter>4)
//			hit = new int[] {x+scale/3,y+scale/8+10,scale/3,3*scale/4};
		hit = new int[] {x, y, scale, scale/2};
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

	public BufferedImage getUFO() {
		return UFO;
	}

	public void setUFO(BufferedImage uFO) {
		UFO = uFO;
	}

	public BufferedImage getUFOLaser() {
		return UFOLaser;
	}

	public void setUFOLaser(BufferedImage uFOLaser) {
		UFOLaser = uFOLaser;
	}

	public BufferedImage getUFOHit() {
		return UFOHit;
	}

	public void setUFOHit(BufferedImage uFOHit) {
		UFOHit = uFOHit;
	}

	public int getDir() {
		return dir;
	}

	public void setDir(int dir) {
		this.dir = dir;
	}

	public int getDamageTimer() {
		return damageTimer;
	}

	public void setDamageTimer(int damageTimer) {
		this.damageTimer = damageTimer;
	}

	public String getStrDirection() {
		return strDirection;
	}

	public void setStrDirection(String strDirection) {
		this.strDirection = strDirection;
	}

}