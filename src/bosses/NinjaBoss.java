package bosses;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import attacks.Shuriken;
import entity.Fireball;
import entity.Player;
import main.GamePanel;

public class NinjaBoss extends Boss{
	private GamePanel gp; private Player player; private Shuriken s;
	private int dir;
	
	private BufferedImage n1L, n2L, n3L, nDL, n1R, n2R, n3R, nDR, image;
	
	private String strDir;
	
	private int lX, rX; //right and left max values for ninja
	private double GRAVITY, vertVelo;
	private int terminalVelo, yGain, minY, fallCounter;
	
	private boolean jumpPhase, fallPhase, jumpCooldown, runCooldown, touchingPlat;
	
	private int shootTimer, damageTimer=0, shurikenCooldown=0;;
	
	public NinjaBoss(GamePanel gpp) {
		this.gp = gpp; player = gp.getPlayer();
		scale = 120;
		x = 1080-scale/4; y=670-scale;
		health = 300;
		maxHealth = 300;
		damage = 15;
		speed = 8;
		counter = 0;
		dir=0;//0 means moving left, 1 means moving right
		counter=0;
		lX=200; rX=1080-scale;
		shootTimer=0;
		s = new Shuriken(this, player, gp);
		
		jumpCooldown = false;
		fallPhase=false; jumpPhase = false;
		runCooldown=false;
		
		terminalVelo = 17;
		yGain = 0;
		GRAVITY = 1; 
		vertVelo = 0;
		fallCounter = 0;
		minY=670;
		strDir="L";
		spriteNum=1;
		spriteCount=0;
		getNinjaImages();
//		damageTimer=0;
//		getUFOImages();
	}
	
	public void getNinjaImages() {
		
		try {
			//renders all images
			n1L = ImageIO.read(getClass().getResourceAsStream("/stage4/ninjaIdleL.png"));
			n2L = ImageIO.read(getClass().getResourceAsStream("/stage4/ninjaRun1L.png"));
			n3L = ImageIO.read(getClass().getResourceAsStream("/stage4/ninjaRun2L.png"));
			nDL = ImageIO.read(getClass().getResourceAsStream("/stage4/ninjaDamL.png"));
			AffineTransform tx = AffineTransform.getScaleInstance(-1, 1);
			tx.translate(-n1L.getWidth(null), 0);
			AffineTransformOp op = new AffineTransformOp(tx, AffineTransformOp.TYPE_NEAREST_NEIGHBOR);
			n1R = op.filter(n1L, null);
			tx.translate(-n2L.getWidth(null), 0);
			n2R = op.filter(n2L, null);
			tx.translate(-n3L.getWidth(null), 0);
			n3R = op.filter(n3L, null);
			tx.translate(-nDL.getWidth(null), 0);
			nDR = op.filter(nDL, null);
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	
	public void update() {
		
		//will randomly jump sometimes if player is above ninja
		if(jumpCooldown || player.getY()+85<y+scale/2) {
			if(!jumpCooldown && (int)(Math.random()*100)==1){
				jumpCooldown = true;
				jumpPhase=true;
			}
			if(jumpCooldown) {
				jump();
			}
		}
		
		//will usually mov every 4.5 seconds, sometimes not
		if(counter%270==269 && Math.random()<.9) {
			
			runCooldown = true;
			if(player.getX()+87<x+scale/2) {
				dir=0;
			}else {
				dir=1;
			}
		}
		
		if(runCooldown) {
			run();
			spriteCount++;
			//for animation
			if(spriteCount > 5) {
				if(spriteNum==1) {
					spriteNum=2;
				}else if(spriteNum==2) {
					spriteNum=3;
				}else {
					spriteNum=1;
				}spriteCount = 0;
			}
		}else {
			spriteNum=1;
		}
		
		//forces it to fall when not on platform and in midair
		if((minY!=670 && !jumpPhase && !touchingPlat) || fallPhase) {
			minY=670;
			fall();
		}
		//throws shuriken sometimes if close in height to player and if cooldown is over
		if(Math.abs(player.getY()+85 - (y+scale/2))<40 && Math.random()<.03 && shurikenCooldown>120) {
			if(!s.isFire()) {
				s.reset();
				shurikenCooldown=0;
			}
				
		}
		if(s.isFire()) {
			
			s.update();
		}
		
		counter++;
		shurikenCooldown++;
		hit = new int[] {x,y,scale,scale};
		
		
	}
	//jump code, causes it to jump using acceleration
	private void jump() {
		if(jumpPhase) {
			vertVelo += GRAVITY;
			if(vertVelo>terminalVelo)
				vertVelo = terminalVelo;
			y-=vertVelo; yGain+=vertVelo;
			if(yGain>=200) {
				jumpPhase = false;
			}
		}else {
			fall();
		}
	}
	//reverse of jump
	private void fall() {
		if(fallCounter == 0) {
			GRAVITY = 1;
			vertVelo = 0;
			fallPhase=true;
			jumpPhase=false;
		}
		if(y+scale<minY) {
			fallCounter = 1;
			vertVelo += GRAVITY;
			if(vertVelo>terminalVelo)
				vertVelo = terminalVelo;
//			y+=vertVelo; 
			y=(int)Math.min(minY, y+vertVelo);
			yGain-=vertVelo;
		}
		else {
			y = minY-scale;
			fallPhase=false;
			jumpCooldown = false;
			fallCounter = 0;
			yGain = 0;
		}
	}
	
	private void run() {
		if(dir==0) {
			x-=speed;
			strDir = "L";
			if(x<=lX) {
				runCooldown=false;
				x=lX;
			}
		}else {
			x+=speed;
			strDir = "R";
			if(x>=rX) {
				runCooldown=false;
				x=rX;
			}
		}
		if((Math.abs((player.getY()+85) - (y+scale/2)) < 15) && Math.random()<.01) {
			runCooldown=false;
		}
	}
	
	public void draw(Graphics2D g2) {
//		g2.setColor(Color.white);
//		g2.fillRect(x, y, scale, scale);
		image = null;
		switch(strDir) {
		case "L":
			if(gp.isBossHit() && damageTimer<5) {
				image = nDL;
				damageTimer++;
			}else {
				if(spriteNum == 1) 
					image = n1L;
				else if(spriteNum == 2)
					image = n2L;
				else if(spriteNum == 3)
					image = n3L;
				damageTimer=0;
				gp.setBossHit(false);
			}
			break;
		case "R":
			if(gp.isBossHit() && damageTimer<5) {
				image = nDR;
				damageTimer++;
			}
			else {
				if(spriteNum == 1)
					image = n1R;
				else if(spriteNum == 2)
					image = n2R;
				else if(spriteNum == 3)
					image = n3R;
				damageTimer=0;
				gp.setBossHit(false);
				break;
			}
		}
		g2.drawImage(image, x, y, scale, scale, null);
		
		if(s.isFire()) {
			s.draw(g2);
		}
		drawHealth(g2);
	}
	
	
	//box around just the ninja's feet, used for standing on platforms
	//(the full 120px box is much wider than the feet, which let it stand on air)
	public int[] getFeetHitbox() {
		return new int[] {x+35, y, 50, scale};
	}
	
	//called when the ninja lands on a platform: snap on top of it and end the fall
	public void land(int platformTop) {
		y = platformTop - scale;
		minY = platformTop;
		vertVelo = 0;
		yGain = 0;
		fallCounter = 0;
		fallPhase = false;
		jumpPhase = false;
		jumpCooldown = false;
		touchingPlat = true;
		hit = new int[] {x,y,scale,scale};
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

	public GamePanel getGp() {
		return gp;
	}

	public void setGp(GamePanel gp) {
		this.gp = gp;
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}

	public int getDir() {
		return dir;
	}

	public void setDir(int dir) {
		this.dir = dir;
	}

	public int getlX() {
		return lX;
	}

	public void setlX(int lX) {
		this.lX = lX;
	}

	public int getrX() {
		return rX;
	}

	public void setrX(int rX) {
		this.rX = rX;
	}

	public double getGRAVITY() {
		return GRAVITY;
	}

	public void setGRAVITY(double gRAVITY) {
		GRAVITY = gRAVITY;
	}

	public double getVertVelo() {
		return vertVelo;
	}

	public void setVertVelo(double vertVelo) {
		this.vertVelo = vertVelo;
	}

	public int getTerminalVelo() {
		return terminalVelo;
	}

	public void setTerminalVelo(int terminalVelo) {
		this.terminalVelo = terminalVelo;
	}

	public int getyGain() {
		return yGain;
	}

	public void setyGain(int yGain) {
		this.yGain = yGain;
	}

	public int getMinY() {
		return minY;
	}

	public void setMinY(int minY) {
		this.minY = minY;
	}

	public int getFallCounter() {
		return fallCounter;
	}

	public void setFallCounter(int fallCounter) {
		this.fallCounter = fallCounter;
	}

	public boolean isJumpPhase() {
		return jumpPhase;
	}

	public void setJumpPhase(boolean jumpPhase) {
		this.jumpPhase = jumpPhase;
	}

	public boolean isFallPhase() {
		return fallPhase;
	}

	public void setFallPhase(boolean fallPhase) {
		this.fallPhase = fallPhase;
	}

	public boolean isJumpCooldown() {
		return jumpCooldown;
	}

	public void setJumpCooldown(boolean jumpCooldown) {
		this.jumpCooldown = jumpCooldown;
	}

	public boolean isRunCooldown() {
		return runCooldown;
	}

	public void setRunCooldown(boolean runCooldown) {
		this.runCooldown = runCooldown;
	}

	public int getShootTimer() {
		return shootTimer;
	}

	public void setShootTimer(int shootTimer) {
		this.shootTimer = shootTimer;
	}

	public boolean isTouchingPlat() {
		return touchingPlat;
	}

	public void setTouchingPlat(boolean touchingPlat) {
		this.touchingPlat = touchingPlat;
	}

	public Shuriken getS() {
		return s;
	}

	public void setS(Shuriken s) {
		this.s = s;
	}

	public BufferedImage getN1L() {
		return n1L;
	}

	public void setN1L(BufferedImage n1l) {
		n1L = n1l;
	}

	public BufferedImage getN2L() {
		return n2L;
	}

	public void setN2L(BufferedImage n2l) {
		n2L = n2l;
	}

	public BufferedImage getN3L() {
		return n3L;
	}

	public void setN3L(BufferedImage n3l) {
		n3L = n3l;
	}

	public BufferedImage getN1R() {
		return n1R;
	}

	public void setN1R(BufferedImage n1r) {
		n1R = n1r;
	}

	public BufferedImage getN2R() {
		return n2R;
	}

	public void setN2R(BufferedImage n2r) {
		n2R = n2r;
	}

	public BufferedImage getN3R() {
		return n3R;
	}

	public void setN3R(BufferedImage n3r) {
		n3R = n3r;
	}

	public BufferedImage getImage() {
		return image;
	}

	public void setImage(BufferedImage image) {
		this.image = image;
	}

	public String getStrDir() {
		return strDir;
	}

	public void setStrDir(String strDir) {
		this.strDir = strDir;
	}
	

}
