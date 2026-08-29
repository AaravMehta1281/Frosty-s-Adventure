package entity;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Laser extends Attack{
	private BufferedImage Lup, Lnorm;

	private boolean continueShot;
	private KeyHandler keyH;
	private GamePanel gp;
	private Player player;
	private String dir;
	private boolean shoot, movingUp;
	private boolean fire; //replaces enter keypress which is now detected in game panel
	private boolean outOfBounds;


	@Override
	public void setHitbox(int x, int y, int w, int h) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int[] getHitbox() {
		// TODO Auto-generated method stub
		return hit;
	}
	
	public Laser(KeyHandler k, GamePanel g, Player p) {
		super();
		keyH = k;
		gp = g;
		player = p;
		continueShot=true;
		speed = 15;
		x = -1; y = -1;
		dir = player.getLeftRight();
		shoot = false;
		fire=false;
		outOfBounds=false;
		hit = new int[] {x+45, y+75, x+95, y+90};
		getImages();
	}
	
	public void getImages() {
		try {
			Lup = ImageIO.read(getClass().getResourceAsStream("/player/LazerGunUp.png"));
			Lnorm = ImageIO.read(getClass().getResourceAsStream("/player/LazerGun.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void update() {
		
		if(x==-1) {
			if(fire) {
				dir = player.getLeftRight();
				shoot = true;
				if(player.getLeftRight().equals("L")) {
					if(movingUp)
						x = player.getX() - player.getScale()/4 + 15;
					else
						x = player.getX() - player.getScale()/4 - 15;
				}else {
					if(movingUp)
						x = player.getX() + player.getScale()/4 + 5; 
					else
						x = player.getX() + player.getScale()/4 + 45; 
				}
				y = player.getY()+10;
				if(movingUp)
					y-=35;
			}
		}
		else {
			shoot = false;
			
			if(movingUp) {
				y-=speed;
			}
			else if(dir.equals("L"))
				x-=speed;
			else if(dir.equals("R"))
				x+=speed;
			if(x<=0-player.getScale() || x>=1280) {
				x = -1;
				y=-1;
				fire=false;
				outOfBounds=true;
			}
		}
		hit = new int[] {x+45, y+75, 50, 15};
	}
	
	public void draw(Graphics2D g2) {
		
		if(!continueShot) {
			x=-1;
			y=-1;
			continueShot=true;
		}
		
		BufferedImage image = null;
		if(x!=-1)
			image = Lnorm;

		g2.drawImage(image, x, y, player.getScale(), player.getScale(), null);
//		g2.setColor(Color.red);
//		g2.setStroke(new BasicStroke((1)));
//		g2.drawRect(x+45, y+75, 50, 15);
//		
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}
	
	public void setDirection() {
		if(gp.getPlayer().getKeyH().upPressed) {
			Lnorm = rotateClockwise90(Lnorm);
			movingUp=true;
		}
	}
	
	public static BufferedImage rotateClockwise90(BufferedImage src) {
		//CITATION https://stackoverflow.com/questions/20959796/rotate-90-degree-to-right-image-in-java
	    int width = src.getWidth();
	    int height = src.getHeight();

	    BufferedImage dest = new BufferedImage(height, width, src.getType());

	    Graphics2D g2 = dest.createGraphics();
	    g2.translate((height - width) / 2, (height - width) / 2);
	    g2.rotate(Math.PI / 2, height / 2, width / 2);
	    g2.drawRenderedImage(src, null);

	    return dest;
	}

	public BufferedImage getLup() {
		return Lup;
	}

	public void setLup(BufferedImage lup) {
		Lup = lup;
	}

	public BufferedImage getLnorm() {
		return Lnorm;
	}

	public void setLnorm(BufferedImage lnorm) {
		Lnorm = lnorm;
	}

	public boolean isContinueShot() {
		return continueShot;
	}

	public void setContinueShot(boolean continueShot) {
		this.continueShot = continueShot;
	}

	public KeyHandler getKeyH() {
		return keyH;
	}

	public void setKeyH(KeyHandler keyH) {
		this.keyH = keyH;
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

	public String getDir() {
		return dir;
	}

	public void setDir(String dir) {
		this.dir = dir;
	}

	public boolean isShoot() {
		return shoot;
	}

	public void setShoot(boolean shoot) {
		this.shoot = shoot;
	}

	public boolean isFire() {
		return fire;
	}

	public void setFire(boolean fire) {
		this.fire = fire;
	}

	public boolean isOutOfBounds() {
		return outOfBounds;
	}

	public void setOutOfBounds(boolean outOfBounds) {
		this.outOfBounds = outOfBounds;
	}

	public boolean isMovingUp() {
		return movingUp;
	}

	public void setMovingUp(boolean movingUp) {
		this.movingUp = movingUp;
	}

	
	
	

	
}