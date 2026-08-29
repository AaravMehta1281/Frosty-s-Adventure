package entity;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;

public class Enemy extends Character{
	
	private Player player;
	private BufferedImage enemy;
	private GamePanel gp;
	private Fireball fB;
	private int w, h, floor; 
	private int direction; //1=go left, 2=go right
	private int aiType, counter; //will tell what kind of AI to do 1 will be following the player until killed, 2 will be just moving in the players direction
	private int damage, fireDir;
	
	private double GRAVITY, vertVelo;
	private int terminalVelo, yGain, minY, fallCounter;
	private boolean jumpPhase, jumpCooldown;
	
	public Enemy(int aiType, int damage, int speed, GamePanel gp) {
		w=100; h=100;y=670-h;
		floor=670;
		this.gp=gp;
		this.speed = speed;
		this.damage = damage;
		setDefaultValues();
//		hit = new int[] {x, y, w, h};
		this.player = gp.getPlayer();
		this.aiType = aiType;
		if(Math.random()<.5) {
			direction = 1;
			x=1280;
		}else {
			direction = 2;
			x=0-w;
		}
		health = 30;
		fB = new Fireball(this, player, gp);
		getEnemySprites();
	}
	
	public void setDefaultValues() {
		health = 20;
		jumpCooldown = false;
		jumpPhase = true;
		terminalVelo = 17;
		yGain = 0;
		GRAVITY = 1; 
		vertVelo = 0;
		fallCounter = 0;
		minY = floor;
		counter=0;
	}
	
	public void getEnemySprites() {
		try {
			enemy = ImageIO.read(getClass().getResourceAsStream("/generalAttacks/Enemy.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void update() {
		if(aiType == 1) {
			if(player.getX()+110<x) {
				fireDir=0;//going left
				if(x-player.getX()-110>400) {
					x-=(int)speed*1.5;
				}else if(x-player.getX()-110>300) {
					x-=speed*.75;
				}else if(x-player.getX()-110>200){
					x-=(int)speed*.35;
				}
			}else if(player.getX()+65>x+w){
				fireDir=1;//going right
				if(player.getX()+65-x-w>400) {
					x+=(int)speed*1.5;
				}else if(player.getX()+65-x-w>300) {
					x+=speed*.75;
				}else if(player.getX()+65-x-w>1200) {
					x+=(int)speed*.35;
				}
			}if(jumpCooldown || player.getY()+85<y+h/2) {
				if(!jumpCooldown && (int)(Math.random()*100)==1){
					jumpCooldown = true;
				}
				if(jumpCooldown) {
					jump();
				}
			}
			if(counter%180==179) {
				fB.reset();
			}
			if(fB.isFire()) {
				fB.update();
			}
	
		}
		else if(aiType==2) {
			if(direction==1) {
				fireDir=0;
				x-=speed*1.2;
			}else {
				fireDir=1;
				x+=speed*1.2;
			}
			if(!jumpCooldown && (int)(Math.random()*100)==1){
				jumpCooldown = true;
			}
			if(jumpCooldown) {
				jump();
			}
			if(counter%120==29) {
				fB.reset();
			}
			if(fB.isFire()) {
				fB.update();
			}
			
		}

		if(fB.isHitP() && !player.isInvincible() && fB.getCounter()<5) {
			player.setDirection("Dam" + player.getLeftRight());
			fB.setCounter(fB.getCounter()+1);
		}
		counter++;
		hit = new int[] {x, y, w, h};
	}
	
	public void jump() {
		if(jumpPhase) {
			vertVelo += GRAVITY;
			if(vertVelo>terminalVelo)
				vertVelo = terminalVelo;
			y-=vertVelo; yGain+=vertVelo;
			if(yGain>=200) {
				jumpPhase = false;
			}
		}else {
			if(fallCounter == 0) {
				GRAVITY = 1;
				vertVelo = 0;
			}
			if(y+h<minY) {
				fallCounter = 1;
				vertVelo += GRAVITY;
				if(vertVelo>terminalVelo)
					vertVelo = terminalVelo;
//				y+=vertVelo; 
				y=(int)Math.min(minY, y+vertVelo);
				yGain-=vertVelo;
			}
			else {
				y = minY-h;
				jumpPhase = true;
				jumpCooldown = false;
				fallCounter = 0;
				yGain = 0;
			}
		}
	}
	
	public void draw(Graphics2D g2) {
		g2.setColor(Color.red);
		g2.drawImage(enemy, x, y, h, h, null);
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
		if(fB.isFire()) {
			fB.draw(g2);
		}
	}

	@Override
	public void setHitbox(int x, int y, int width, int height) {
		hit[0]=x;
		hit[1]=y;
		hit[2]=width;
		hit[3]=height;
		
	}

	@Override
	public int[] getHitbox() {
		// TODO Auto-generated method stub
		return hit;
	}

	public Player getPlayer() {
		return player;
	}

	public void setPlayer(Player player) {
		this.player = player;
	}

	public int getW() {
		return w;
	}

	public void setW(int w) {
		this.w = w;
	}

	public int getH() {
		return h;
	}

	public void setH(int h) {
		this.h = h;
	}

	public int getFloor() {
		return floor;
	}

	public void setFloor(int floor) {
		this.floor = floor;
	}

	public int getDirection() {
		return direction;
	}

	public void setDirection(int direction) {
		this.direction = direction;
	}

	public int getAiType() {
		return aiType;
	}

	public void setAiType(int aiType) {
		this.aiType = aiType;
	}

	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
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

	public boolean isJumpCooldown() {
		return jumpCooldown;
	}

	public void setJumpCooldown(boolean jumpCooldown) {
		this.jumpCooldown = jumpCooldown;
	}

	public BufferedImage getEnemy() {
		return enemy;
	}

	public void setEnemy(BufferedImage enemy) {
		this.enemy = enemy;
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

	public int getFireDir() {
		return fireDir;
	}

	public void setFireDir(int fireDir) {
		this.fireDir = fireDir;
	}

//	public int getHealth() {
//		return health;
//	}
//
//	public void setHealth(int health) {
//		this.health = health;
//	}
//	
	

}