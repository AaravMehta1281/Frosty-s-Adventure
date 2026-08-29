package bosses;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import attacks.BranchAttack;
import main.GamePanel;

public class TreeBoss extends Boss{

	private BufferedImage tree1, tree1H, burrow;
	private int dir, damageTimer=0, attackCooldown, burrowCounter, oldY;
	private String strDirection;
	private boolean canBurrow, showBurrow;

	
	public TreeBoss(GamePanel gp) {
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
		burrowCounter=0;
		oldY=y;
		canBurrow=false;
		showBurrow = false;
		getSnowmanImages();
		
		
	}
	
	public void getSnowmanImages() {
		try {
			//renders all images
			tree1 = ImageIO.read(getClass().getResourceAsStream("/stage2/treeBoss.png"));
			tree1H = ImageIO.read(getClass().getResourceAsStream("/stage2/treeBossDam.png"));
			burrow = ImageIO.read(getClass().getResourceAsStream("/stage2/burrow.png"));
	
			
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	

	public void draw(Graphics2D g2) {
		BufferedImage image = null;

		if(gp.isBossHit() && damageTimer<5) {
			image = tree1H;
			damageTimer++;
		}else {
			image = tree1;
			damageTimer=0;
			gp.setBossHit(false);
		}
			
		
		g2.drawImage(image, x, y, scale, scale, null);
		drawHealth(g2);
		if(showBurrow) {
			g2.drawImage(burrow, x, 650, 160, 160, null);
		}
		
	}


	public void update() {
		// TODO Auto-generated method stub
//		System.out.println(strDirection);
		counter=gp.getBossCounter();
		if(health<=maxHealth*.75) {
			if(counter%240==1 || canBurrow) {
				burrow();
			}
			counter++;
		}
		else {
			gp.setBossCounter(0);
		}
		
		hit = new int[] {x+scale/3,y+scale/8+10,scale/3,3*scale/4};
		
		
	}
	
	public void burrow() {
		canBurrow=true;
		if(y<720 && burrowCounter==0) {
			y+=5;
		}else {
			burrowCounter++;
			if(burrowCounter==1) {
				x = (int) (Math.random()*(1280-scale)+30);
			}
			else if(burrowCounter<35) {
				showBurrow = true;
			}
			else  {
				showBurrow = false;
				if(y>oldY) {
					y-=5;
				}	
				else {
					y=oldY;
					burrowCounter=0;
					canBurrow=false;
				}
			}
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
