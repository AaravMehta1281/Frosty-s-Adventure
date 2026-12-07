package entity;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;
import main.KeyHandler;

public class Player extends Character {
	//add cooldown if possible
	BufferedImage walk1L, walk1R, walk2L, walk2R, walk3L, walk3R, lookUpL, lookUpR, jumpUpL, jumpUpR, landL, landR, crouchL, crouchR, hitWhiteL, hitWhiteR, hitRedL, hitRedR, gunshotL, gunshotR, gunshotUpL, gunshotUpR, gunshotRecoilL, gunshotRecoilR, gunshotRecoilUpL, gunshotRecoilUpR, gunNotShootingL, gunNotShootingR, gunNotShootingUpL, gunNotShootingUpR, deadL, deadR; 				
	private String direction, leftRight;
	private boolean isFalling, checkCooldown, fallThroughPlatform;
	private double GRAVITY, vertVelo;
	private int terminalVelo, fallCounter, jumpCounter, yGain, scale, minY;
	private long cooldown, time, lastAttack;
	private KeyHandler keyH;
	private GamePanel gp;
//	public boolean onPlatform;
	private boolean touchingAnything;
	private boolean jumpPhase;
	private boolean invincible;
	private BufferedImage image;
	private int floor;
	private boolean skid;
	private int xAcc, skidCounter;


	public Player(KeyHandler keyH, GamePanel gp, int f) {
		//Constructor
		super();
		this.keyH = keyH;
		this.gp = gp;
		floor = f;
		setDefaultValues();
		getPlayerImages();
//		hit = new int[] {x, y, x+scale, y+scale};
	}
	
	public void setDefaultValues() {
		//sets default values
		x = 600;
		y = floor;
		speed = 6;
		health = 100;
		direction = "L";
		leftRight = "L";
		isFalling = false;
		invincible=false;
		fallThroughPlatform = false;
		terminalVelo = 17;
		fallCounter = 0;
		jumpCounter = 0;
		yGain = 0;
		GRAVITY = 1; 
		vertVelo = 0;
		cooldown = 0;
		lastAttack = 0;
		scale = 160;
		time = 0;
		checkCooldown = false;
		minY = floor;
		xAcc = 5;
		skidCounter=0;
//		onPlatform = false;
		hit= new int[]{x+60, y+50, 55, 70};
	}
	
	public void getPlayerImages() {
			
		try {
			//renders all images
			walk1L = ImageIO.read(getClass().getResourceAsStream("/player/walk1Left.png"));
			walk1R = ImageIO.read(getClass().getResourceAsStream("/player/walk1Right.png"));
			walk2L = ImageIO.read(getClass().getResourceAsStream("/player/walk2Left.png"));
			walk2R = ImageIO.read(getClass().getResourceAsStream("/player/walk2Right.png"));
			walk3L = ImageIO.read(getClass().getResourceAsStream("/player/walk3Left.png"));
			walk3R = ImageIO.read(getClass().getResourceAsStream("/player/walk3Right.png"));
			lookUpL = ImageIO.read(getClass().getResourceAsStream("/player/lookUpLeft.png"));
			lookUpR = ImageIO.read(getClass().getResourceAsStream("/player/lookUpRight.png")); 
			jumpUpL = ImageIO.read(getClass().getResourceAsStream("/player/jumpUpLeft.png"));
			jumpUpR = ImageIO.read(getClass().getResourceAsStream("/player/jumpUpRight.png"));
			landL = ImageIO.read(getClass().getResourceAsStream("/player/jumpLandLeft.png"));
			landR = ImageIO.read(getClass().getResourceAsStream("/player/jumpLandRight.png"));
			crouchL = ImageIO.read(getClass().getResourceAsStream("/player/crouchLeft.png"));
			crouchR = ImageIO.read(getClass().getResourceAsStream("/player/crouchRight.png")); 
			hitWhiteL = ImageIO.read(getClass().getResourceAsStream("/player/hitWhiteLeft.png"));
			hitWhiteR = ImageIO.read(getClass().getResourceAsStream("/player/hitWhiteRight.png")); 
			hitRedL = ImageIO.read(getClass().getResourceAsStream("/player/hitRedLeft.png"));
			hitRedR = ImageIO.read(getClass().getResourceAsStream("/player/hitRedRight.png"));  
			gunshotL = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingLeft.png")); 
			gunshotR = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingRight.png")); 
			gunshotUpL = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingUpLeft.png")); 
			gunshotUpR = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingUpRight.png")); 
			gunshotRecoilL = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingLeft=Recoil=.png")); 
			gunshotRecoilR = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingRight=Recoil=.png")); 
			gunshotRecoilUpL = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingUpLeft=Recoil=.png")); 
			gunshotRecoilUpR = ImageIO.read(getClass().getResourceAsStream("/player/gunShootingUpRight=Recoil=.png")); 
			gunNotShootingL = ImageIO.read(getClass().getResourceAsStream("/player/gunNOTShootingLeft.png")); 
			gunNotShootingR = ImageIO.read(getClass().getResourceAsStream("/player/gunNOTShootingRight.png")); 
			gunNotShootingUpL = ImageIO.read(getClass().getResourceAsStream("/player/gunNOTShootingUpLeft.png")); 
			gunNotShootingUpR = ImageIO.read(getClass().getResourceAsStream("/player/gunNOTShootingUpRight.png")); 
			deadL = ImageIO.read(getClass().getResourceAsStream("/player/deadFaceLeft.png")); 
			deadR = ImageIO.read(getClass().getResourceAsStream("/player/deadFaceRight.png")); 
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	public void resetGravity() {
		//resets gravity
		GRAVITY = 1;
		vertVelo = 0;
	}
	
	public void update() {
//		System.out.println(gp.getMovingEntities().toString());
		if(keyH.upPressed || keyH.leftPressed || keyH.downPressed || keyH.rightPressed || keyH.enterPressed) {
			if(keyH.upPressed) {
				direction = "U" + leftRight;
			}
			if(keyH.downPressed) {
				direction = "D" + leftRight;
				if(minY<floor) {
					fallThroughPlatform=true;
					minY=floor;
				}

			}
			if(keyH.leftPressed) {
				leftRight = "L";
				direction = "L";
				x -= speed;
				if(x<-65) {
					x=-65;
				}
			}
			if(keyH.rightPressed) {
				leftRight = "R";
				direction = "R";
				x += speed;
				if(x>1280-hit[2]-75) {
					x=1280-hit[2]-75;
				}
			}
			if(keyH.enterPressed) {
				if(keyH.upPressed) {
					direction = "SU" + leftRight;
				}else
					direction = "S" + leftRight;
			}
			//helps with animation
			if(time<=lastAttack+cooldown || !((keyH.spacePressed  && (!isFalling || yGain<=40)) || (keyH.fallActivated || isFalling))) {
				spriteCount++;
				if(spriteCount > 5) {
					if(spriteNum==1) {
						spriteNum=2;
					}else if(spriteNum==2) {
						spriteNum=3;
					}else {
						spriteNum=1;
					}spriteCount = 0;
				}
			}


			
		}
		//idle sprite
		else if(!(keyH.fallActivated || isFalling || keyH.downPressed)){
			spriteNum = 1;
//			if(direction.substring(0, 1).equals("D"))
			direction = leftRight;
		}
		//jump code
		if(keyH.spacePressed  && (!isFalling)) {
			jumpPhase = true;
			jumpCounter = 1;
			direction = "J" + leftRight;
			vertVelo += GRAVITY;
			if(vertVelo>terminalVelo)
				vertVelo = terminalVelo;
			y-=vertVelo; yGain+=vertVelo;
			if(yGain>=200) {
				isFalling = true;
			}
			spriteNum = 3;
		}
		//fall code
		if(isFalling || keyH.fallActivated || fallThroughPlatform){
			jumpPhase = false;
			isFalling = true;
			direction = "F" + leftRight;
			jumpCounter = 0;
			lastAttack = time;
			if(fallCounter==0)
				resetGravity();
			if(y<minY) {
				vertVelo += GRAVITY;
				if(vertVelo>terminalVelo)
					vertVelo = terminalVelo;
//				y+=vertVelo; 
				y=(int)Math.min(minY, y+vertVelo);
				fallCounter=1; yGain-=vertVelo;
			}
			else {
				y = minY;
				fallCounter = 0;
				isFalling = false;
				keyH.setFallActivated(false);
				yGain = 0;
				direction = leftRight;
			}

		}
		//resets this variable to false upon hitting ground
		if(y==floor)
			fallThroughPlatform=false;
//		Does skid: If moving with gun, the player will "skid" for a second
		if(keyH.leftRightReleased && skid && !keyH.enterPressed) {
			skid=true;
			if(leftRight.equals("L")) {
				x-=xAcc;
			}else {
				x+=xAcc; 
			}
			if(skidCounter%12==11)
				xAcc--;
			skidCounter++;
			if(xAcc<=0) {
				skid=false;
				xAcc=5;
				skidCounter=0;
			}
		}
	}

	public void draw(Graphics2D g2) {
//		g2.setColor(Color.white);
//		g2.fillRect(x, y, 20, 20);
		//switch for animations
		image = null;
		boolean wentDown=false;
		if(health<=0) {
			if(direction.substring(direction.length()-1).equals("L")) {
				image=deadL;
			}else {
				image=deadR;
			}
		} else {
		switch(direction) {
			case "L":
				if(spriteNum == 1)
					image = walk2L;
				else if(spriteNum == 2)
					image = walk1L;
				else if(spriteNum == 3)
					image = walk3L;
				break;
			case "R":
				if(spriteNum == 1)
					image = walk2R;
				else if(spriteNum == 2)
					image = walk1R;
				else if(spriteNum == 3)
					image = walk3R;
				break;
			case "UL":
				image = lookUpL;
				break;
			case "UR":
				image = lookUpR;
				break;
			case "DL":
				image = crouchL;
				y+=5;
				wentDown=true;
				break;
			case "DR":
				image = crouchR;
				y+=5;
				wentDown=true;
				break;
			case "JL":
				if(spriteNum == 1)
					image = crouchL;
				else if(spriteNum == 2)
					image = walk2L;
				else if(spriteNum == 3)
					image = jumpUpL;
				break;
			case "JR":
				if(spriteNum == 1)
					image = crouchR;
				else if(spriteNum == 2)
					image = walk2R;
				else if(spriteNum == 3)
					image = jumpUpR;
				break;
			case "FL":
				if(spriteNum == 1)
					image = landL;
				else if(spriteNum == 2)
					image = crouchL;
				else if(spriteNum == 3)
					image = walk2L;
				break;
			case "FR":
				if(spriteNum == 1)
					image = landR;
				else if(spriteNum == 2)
					image = crouchR;
				else if(spriteNum == 3)
					image = walk2R;
				break;
			case "SL":
				if(spriteNum == 1)
					image = gunNotShootingL;
				else if(spriteNum == 2)
					image = gunshotL;
				else if(spriteNum == 3) {
					image = gunshotRecoilL;
				}
				break;
			case "SR":
				if(spriteNum == 1)
					image = gunNotShootingR;
				else if(spriteNum == 2)
					image = gunshotR;
				else if(spriteNum == 3) {
					image = gunshotRecoilR;
				}
				break;
			case "SUL":
				image = gunshotUpL;
				break;
			case "SUR":
				image = gunshotUpR;
				break;
			case "DamL":
				image = hitRedL;
				break;
			case "DamR":
				image = hitRedR;
				break;
			}
		}
		
		//sets skid
		if(direction.substring(0,1).equals("S") && (keyH.rightPressed || keyH.leftPressed)) {
			speed=8;
			skid=true;
		}
		else {
			speed=6;
//			skid=false;
		}
		
		g2.drawImage(image, x, y, scale, scale, null);
		hit=new int[] {x+65, y+50, 45, 70};
		//checks if invinciblle and draws sheild
		if(invincible) {
			g2.setStroke(new BasicStroke((4)));
			g2.setColor(Color.cyan);
			g2.drawOval(hit[0]-30, hit[1]-50, hit[2]+60, hit[3]+70);
		}
		
//		g2.setStroke(new BasicStroke((10)));
		//draw healthbar
		g2.setColor(Color.black);
		g2.fillRect(5, 5, 210, 30);
		if(health>100) {
			g2.setColor(Color.green);
			g2.fillRect(215, 5, (health-100)*2, 30);
		}
		g2.setColor(Color.red);
		g2.fillRect(10, 10, Math.max(0, health*2), 20);
		

		//does crouch stuff
		if(wentDown) {
			y-=5;
			hit=new int[] {x+60, y+85, 55, 35};
		} else {
			hit=new int[] {x+60, y+50, 55, 70};
		}
//		g2.setColor(Color.red);
//		g2.setStroke(new BasicStroke((4)));
//		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);

	}
	
	
	//getters and setters
	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) { 
		if(!invincible) {
		this.health = health;
		} else {
			if(health>=this.health) {
				this.health=health;
			}
		}
	}

	public boolean isFalling() {
		return isFalling;
	}

	public void setFalling(boolean isFalling) {
		this.isFalling = isFalling;
	}

	public String getDirection() {
		return direction;
	}

	public void setDirection(String direction) {
		this.direction = direction;
	}

	public String getLeftRight() {
		return leftRight;
	}

	public void setLeftRight(String leftRight) {
		this.leftRight = leftRight;
	}

	public boolean isCheckCooldown() {
		return checkCooldown;
	}

	public void setCheckCooldown(boolean checkCooldown) {
		this.checkCooldown = checkCooldown;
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

	public int getFallCounter() {
		return fallCounter;
	}

	public void setFallCounter(int fallCounter) {
		this.fallCounter = fallCounter;
	}

	public int getJumpCounter() {
		return jumpCounter;
	}

	public void setJumpCounter(int jumpCounter) {
		this.jumpCounter = jumpCounter;
	}

	public int getyGain() {
		return yGain;
	}

	public void setyGain(int yGain) {
		this.yGain = yGain;
	}

	public int getScale() {
		return scale;
	}

	public void setScale(int scale) {
		this.scale = scale;
	}

	public long getCooldown() {
		return cooldown;
	}

	public void setCooldown(long cooldown) {
		this.cooldown = cooldown;
	}

	public long getTime() {
		return time;
	}

	public void setTime(long time) {
		this.time = time;
	}

	public long getLastAttack() {
		return lastAttack;
	}

	public void setLastAttack(long lastAttack) {
		this.lastAttack = lastAttack;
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
	public int getMinY() {
		return minY;
	}

	public void setMinY(int minY) {
		this.minY = minY;
	}

	public boolean isTouchingAnything() {
		return touchingAnything;
	}

	public void setTouchingAnything(boolean touchingAnything) {
		this.touchingAnything = touchingAnything;
	}

	public boolean isJumpPhase() {
		return jumpPhase;
	}

	public void setJumpPhase(boolean jumpPhase) {
		this.jumpPhase = jumpPhase;
	}

	public BufferedImage getImage() {
		return image;
	}

	public void setImage(BufferedImage image) {
		this.image = image;
	}

	public int getFloor() {
		return floor;
	}

	public void setFloor(int floor) {
		this.floor = floor;
	}

	public boolean isFallThroughPlatform() {
		return fallThroughPlatform;
	}

	public void setFallThroughPlatform(boolean fallThroughPlatform) {
		this.fallThroughPlatform = fallThroughPlatform;
	}

	@Override
	public int[] getHitbox() {
		// TODO Auto-generated method stub
		return hit;
	}

	@Override
	public void setHitbox(int x, int y, int w, int h) {
		hit[0]=x;
		hit[1]=y;
		hit[2]=w;
		hit[3]=h;
		
	}

	public boolean isInvincible() {
		return invincible;
	}

	public void setInvincible(boolean invincible) {
		this.invincible = invincible;
	}

	public boolean isSkid() {
		return skid;
	}

	public void setSkid(boolean skid) {
		this.skid = skid;
	}

	public int getSkidCounter() {
		return skidCounter;
	}

	public void setSkidCounter(int skidCounter) {
		this.skidCounter = skidCounter;
	}
	
	
	
	
	
}