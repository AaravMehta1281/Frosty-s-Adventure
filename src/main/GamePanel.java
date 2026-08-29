package main;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

import attacks.FallAttack;
import attacks.SpikyPlatform;
import attacks.SweepAttack;
import bosses.Boss;
import bosses.NinjaBoss;
import entity.Attack;
import entity.Character;
import entity.Enemy;
import entity.Entity;
import entity.Laser;
import entity.Platform;
import entity.Player;
import entity.PowerUp;
import entity.Health;
import entity.Shield;
import stages.Stage;
import stages.Stage1;
import stages.Stage2;
import stages.Stage3;
import stages.Stage4;
import stages.Stage5;

public class GamePanel extends JPanel implements Runnable{
	Sound sound = new Sound();
	Thread gameThread;
	KeyHandler keyH = new KeyHandler();
	mouser click=new mouser();
	Player player = new Player(keyH, this, 550);
	startScreen intro=new startScreen(this);
	levelSelect levels=new levelSelect();
	deathAnim dead=new deathAnim();
	winScreen winny=new winScreen();
	

	private BufferedImage bg;
	private ArrayList<Entity> stationaryEntities = new ArrayList<Entity>();
	private ArrayList<Entity> movingEntities = new ArrayList<Entity>();
	private ArrayList<Attack> attacks = new ArrayList<Attack>();
	private ArrayList<Attack> bossAttacks = new ArrayList<Attack>();
	private ArrayList<PowerUp> powerups = new ArrayList<PowerUp>(); //fill

	private int powerUpTimer=0;
	private int timeBetweenPowerups=2; // change this to change amt of time between powerup spwans in seconds
	private int laserTimer=0;
	private double laserDelay=0.5; //can change this to change time between lasers in seconds
	private int overallTimer = 0;
	private int attackNum = 0;
	private int bossAttackNum = 0;
	
	private int attackCooldown = 60;
	private int minAttackCooldown = 60; //time between attacks
	private int attackCooldownChecker = 0;
	private boolean isAttacking = false;
	
	private int bossAttackCooldown = 180;
	private int bossAttackCooldownChecker = 0;
	private boolean isBossAttacking = false;
	private boolean hasBossAttacks;
	
	private int attackCooldownSteps=0;
	private int shieldTimer = 0;
	private int invincibilityFrames;
	private boolean endIFrames = false;
	private boolean hasShield=false;
	private boolean tookDamage = false;;
	private boolean bossHit=false;
	private ArrayList<FallAttack> rain = new ArrayList<FallAttack>();
	private boolean rainRemover = false;
	private boolean rainActivated;
	private boolean bossDead;
	private int bossNumCounter;
	public int deathTimer=0;
	
	private int bossCounter;
	private int screenSelect=0; //1,2,3,4,5 for stage numbers, 0 for start, 9 for loading, 8 for demo
	private int mouseX;
	private int mouseY;
	Stage stage;
	
	//sets up screen in 16 x 9 format
	int scale = 80;
	int screenWidth = scale * 16; //1280
	int screenLength = scale * 9; //720
	
	
	
	//FPS
	int FPS = 60;
	//constructor
	public GamePanel(int stageNum) {
		this.setPreferredSize(new Dimension(screenWidth,screenLength));
		this.setBackground(Color.black);
		this.setDoubleBuffered(true);
		this.addKeyListener(keyH);
		this.setFocusable(true);
		screenSelect=stageNum;
		addMouseListener(click);
//		
//		if(screenSelect==1) {
//			stage = new Stage1(this, player);
//		}
//		else if(screenSelect==2) {
//			stage = new Stage2(this, player);
//		}
//		else if(screenSelect==3) {
//			stage = new Stage3(this, player);
//		}
//		else if(screenSelect==4) {
//			stage = new Stage4(this, player);
//		}
//		else if(screenSelect==5) {
//			stage = new Stage5(this, player);
//		}
//		else {
//			
//		}
		
		if(bossAttacks.size()==0) {
			hasBossAttacks=false;
		}else {
			hasBossAttacks=true;
		}
		
	}

	//starts game
	public void startGameThread() {
		gameThread = new Thread(this);
		gameThread.start();
	}
	
	//runs game
	public void run() {
		while(gameThread!=null) {
			if(screenSelect>=1&&screenSelect<=5) {
				gameRun();
			} else {
				systemRun();
			}
		}
	}
	
	//is whats called when game is actually being played
	private void gameRun() {

		//Initializing variables that allow program to work on a frameRate, i.e. allow the program to update 60 frames per second
		double drawInterval = 1000000000/FPS;
		double delta = 0;
		long lastTime = System.nanoTime();
		long currentTime;
		long timer = 0;
		int drawCount = 0;
		
		boolean done=false;
		
		while(gameThread!=null) {
			
			//allows frameRate to work
			currentTime = System.nanoTime();
			delta += (currentTime - lastTime) / drawInterval;
			timer += (currentTime - lastTime);
			lastTime = currentTime;
			
			if(delta>=1) {
				//UPDATE - update information
				
				if(player.getHealth()>0&&!bossDead) {
					update();
				//DRAW - draw updated informtion to the screen
				} else if(player.getHealth()<=0){
					stopMusic();
					playSE(5);
					//do death screen here <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
					if(!done) {
						deathTimer=0;
						done=true;
					}
						if(deathTimer>100) {
							screenSelect=7;//death screen
							break; //UNDO SET TO NULL IN RESET METHOD<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<
						}
					
				} else if(bossDead) {
					stopMusic();
					playSE(6);
					screenSelect=6; //win screen
					break;
				}
				repaint();
				delta--;
				drawCount++;
				attackCooldownChecker++;
				bossAttackCooldownChecker++;
				invincibilityFrames++;
				shieldTimer++;
				powerUpTimer++;
				laserTimer++;
				bossCounter++;
				deathTimer++;
				overallTimer++;
				player.setSkid(false);
				
			}
			
			if (timer>=1000000000) {
				System.out.println("Current FPS: " + drawCount);
				drawCount = 0;
				timer = 0;
				
			}
			
			
		}
	}
	
	//is whats run when on a menue screen (i.e death, title, level select, win)
	private void systemRun() {
		//Initializing variables that allow program to work on a frameRate, i.e. allow the program to update 60 frames per second
				double drawInterval = 1000000000/FPS;
				double delta = 0;
				long lastTime = System.nanoTime();
				long currentTime;
				long timer = 0;
				int drawCount = 0;
				
				while(gameThread!=null) {
					//allows frameRate to work
					currentTime = System.nanoTime();
					delta += (currentTime - lastTime) / drawInterval;
					timer += (currentTime - lastTime);
					lastTime = currentTime;
					
					if(delta>=1) {
						update();
						repaint();
						delta--;
						drawCount++;		
					}
					
					if (timer>=1000000000) {
						drawCount = 0;
						timer = 0;
						
					} if(screenSelect>=1&&screenSelect<=5) {
						break;
					
					}
				}
			
	}
	//updates overall
	public void update() {
		if(screenSelect>=1&&screenSelect<=5) {
			gameUpdate(); //probably reset variables at beginning of each level, make method here & call in level Select class when level is picked?
		} else {
			startScreensUpdate();
		}
	}
	//updates game
	private void gameUpdate() {
		
//		System.out.println(attacks.toString());
//		System.out.println(bossAttacks.toString());
		
		//laser delay
		if( keyH.enterPressed) {
			if(laserTimer>=60*laserDelay) {
//				movingEntities.add(lasers.remove(0));
				movingEntities.add(new Laser(keyH, this, player));
				((Laser)(movingEntities.get(movingEntities.size()-1))).setFire(true); //takes laser just added to end of array list & shoots it
				((Laser)(movingEntities.get(movingEntities.size()-1))).setOutOfBounds(false);
				((Laser)(movingEntities.get(movingEntities.size()-1))).setMovingUp(false);
				((Laser)(movingEntities.get(movingEntities.size()-1))).setDirection();
				laserTimer=0;
			}
		}
		
		player.setTouchingAnything(false); //resets touching
		
		
		//adds attack if cooldown's over
		if(!isAttacking && attackCooldownChecker>attackCooldown) {
			attackNum = (int)(Math.random()*attacks.size());
			isAttacking = true;
		}
		else if(isAttacking){
			if(attacks.get(attackNum) instanceof FallAttack)
				fallAttack(stage.getFallAttack());
			else
				attacks.get(attackNum).update();
		}
		//adds boss attack if cooldown's over
		if(hasBossAttacks) {
			if(!isBossAttacking && bossAttackCooldownChecker>bossAttackCooldown) {
				bossAttackNum = (int)(Math.random()*bossAttacks.size());
				isBossAttacking = true;
			}
			else if(isBossAttacking){
				bossAttacks.get(bossAttackNum).update();
			}
		}
		//updates everything
		for(int i=0; i<movingEntities.size(); i++) {
			movingEntities.get(i).update();
			if(movingEntities.get(i) instanceof NinjaBoss) {
				((NinjaBoss) movingEntities.get(i)).setTouchingPlat(false);
			}
		}
		boolean ranOnce=false;
		for(int i=0; i<movingEntities.size(); i++) {
			for(int j=0; j<stationaryEntities.size(); j++) {
				//check for player-platform collsiions
				if(movingEntities.get(i) instanceof Player) {
					if(player.touch(stationaryEntities.get(j))) {
						player.setTouchingAnything(true);
						if(player.touch(stationaryEntities.get(j), 3) && stationaryEntities.get(j) instanceof Platform && !player.isFallThroughPlatform()) {
							if(player.isFalling()) {
								player.setY(stationaryEntities.get(j).getHitbox()[1]-120);
								player.setMinY(stationaryEntities.get(j).getHitbox()[1]-120);
								break;
							}
						}
					}
				}
				//check for ninjaBoss-platform collsiions
				if(movingEntities.get(i) instanceof NinjaBoss) {
					if(movingEntities.get(i).touch(stationaryEntities.get(j), 3) && stationaryEntities.get(j) instanceof Platform) {
						((NinjaBoss) movingEntities.get(i)).setTouchingPlat(true);
						if(((NinjaBoss) movingEntities.get(i)).isFallPhase()) {
							movingEntities.get(i).setY(stationaryEntities.get(j).getHitbox()[1]-120);
							((NinjaBoss) movingEntities.get(i)).setMinY(stationaryEntities.get(j).getHitbox()[1]);
							break;
						}
					}
				}
				
				
				//checks laser collisions
				else if(movingEntities.get(i) instanceof Laser) { //MAKE SURE THIS WORKS, ADDED AS MOVING ENTITIES INSTEAD OF LASER B/C NEED MORE THAN ONE LASER
					if(movingEntities.get(i).touch(stationaryEntities.get(j))) {
						((Laser)(movingEntities.get(i))).setContinueShot(false);
						((Laser)(movingEntities.get(i))).setFire(false);
//						lasers.add((Laser)(movingEntities.remove(i)));
						movingEntities.remove(i);
						i--;
					} else if(((Laser)(movingEntities.get(i))).isOutOfBounds()) {
//						lasers.add((Laser)(movingEntities.remove(i)));
						movingEntities.remove(i);
						i--;
					}
				}
				//checks powerUp collisions
				else if (movingEntities.get(i) instanceof PowerUp) { //ADD ALL POWERUPS TO MOVING ENTITIES ARRAY
					if(movingEntities.get(i).touch(player)) {
						if(movingEntities.get(i) instanceof Health) {
							if(!ranOnce) {
								player.setHealth(player.getHealth()+((Health)(movingEntities.get(i))).getHealthBoost());
								ranOnce=true;
							}
						} else if(movingEntities.get(i) instanceof Shield) {
							if(!ranOnce) {
								player.setInvincible(true); //ADD A TIMER SO IT SETS TO FALSE AFTER A CERTAIN PERIOD OF TIME (5 SECS)
								shieldTimer=0;
								hasShield=true;
								ranOnce=true;
							}
						}
						//IMPLEMENT OTHER POWERUPS HERE
						((PowerUp)(movingEntities.get(i))).used(); // resets powerup immediately
						powerUpTimer=0; //resets timer for cooldown between powerups
					}
				}
				//checks boss-player collision
				else if (movingEntities.get(i) instanceof Boss) { //ADD ALL POWERUPS TO MOVING ENTITIES ARRAY
					if(movingEntities.get(i).touch(player)) {
						if(!endIFrames) {
							player.setHealth(player.getHealth() - attacks.get(attackNum).getDamage());
							tookDamage = true;
							invincibilityFrames = 0;
						}
						cooldown();
						break;
					}
				}
			}
			bossNumCounter=0;
			for(int k=0; k<movingEntities.size(); k++) {
				//checks to see if there are bosses
				if(movingEntities.get(k) instanceof Boss) {
					bossNumCounter++;
				}
				//checks laser-moving entity collision
				if(movingEntities.get(i) instanceof Laser) {
					if(k!=i && movingEntities.get(i).touch(movingEntities.get(k))) {
						if(movingEntities.get(k) instanceof Enemy || movingEntities.get(k) instanceof Boss) {
							((Character) movingEntities.get(k)).setHealth(((Character) movingEntities.get(k)).getHealth() - 10);
							if(((Character)movingEntities.get(k)) instanceof Boss) {
								bossHit=true;//doesnt do anything yet, need to find a way to make boss display hit animation
//								if(((Character) movingEntities.get(k)).getHealth()<=0 && !(stage instanceof Stage3)) {
//									bossDead=true;
//									//ifefuwhefhewfheiwfhueih
//								}
							}
							if(((Character) movingEntities.get(k)).getHealth()<=0) {
								movingEntities.remove(k);
								k--;
								i--;
							}
							
							((Laser)(movingEntities.get(i))).setContinueShot(false);
							((Laser)(movingEntities.get(i))).setFire(false);
							movingEntities.remove(i);
							i--;
							
							

						}
					}
				//checks enemy-player collision
				}else if(movingEntities.get(i) instanceof Enemy) {
					if(k!=i && movingEntities.get(i).touch(movingEntities.get(k))) {
						if(movingEntities.get(k) instanceof Player) {
							if(!endIFrames) {
								player.setHealth(player.getHealth() - ((Enemy) movingEntities.get(i)).getDamage());
								invincibilityFrames = 0;
							}
							cooldown();
						}
					}
				}
			}
		}
		//chcekcs player-attack collisions
		if(player.touch(attacks.get(attackNum)) && !(attacks.get(attackNum) instanceof FallAttack)) {
			if(!endIFrames) {
				player.setHealth(player.getHealth() - attacks.get(attackNum).getDamage());
				tookDamage = true;
				invincibilityFrames = 0;
			}
			cooldown();
		}
		//checks boss attack -player collisions
		if(hasBossAttacks && player.touch(bossAttacks.get(bossAttackNum))) {
			if(!endIFrames) {
				player.setHealth(player.getHealth() - bossAttacks.get(bossAttackNum).getDamage());
				tookDamage = true;
				invincibilityFrames = 0;
			}
			cooldown();
		}
		//forces player to fall when not touching platforms
		if(!player.isTouchingAnything() && player.getMinY()!=550 && !player.isJumpPhase()) {
			player.setFalling(true);
			player.setMinY(550);
		}
		
		//sheild timer
		if(shieldTimer>=60*Shield.getShieldTime()&&hasShield) { //after 5 seconds of shield
			player.setInvincible(false);
			hasShield=false;
		}
		powerUpActivation(); //moves each powerup, only drops 1 at a time and only 1 powerup will be on the screen at a time
		//ADD POWERUP TIMER
		if(tookDamage) {
			if(invincibilityFrames<5&&!player.isInvincible()) {
				player.setDirection("Dam" + player.getLeftRight());
			}
		}
		
		if(bossNumCounter==0)
			bossDead=true;
		
		if(overallTimer%600==599 && attackCooldown>minAttackCooldown) {
			attackCooldown-=attackCooldownSteps;
		}
		
	}
	//figures out which screen is active
	private void startScreensUpdate(){
		boolean touch=false;
		if(click.clicked) {
			if(sound.getClip()!=null)
				stopMusic();
			if(screenSelect==0) { //start screen
				if(touches(click.x, click.y, intro.getStart().getHit())){
					intro.getStart().setClickDown(true);
					touch=true;
				} else if(touches(click.x, click.y, intro.getDemo().getHit())) {
					intro.getDemo().setClickDown(true);
					touch=true;
				}
			} else if(screenSelect==9||screenSelect==8) { //level select
				for (int i = 0; i < levels.getButtons().length; i++) {
					if (touches(click.x, click.y, levels.getButtons()[i].getHit())) {
						levels.getButtons()[i].setClickDown(true);
						touch=true;
					}
				}
			} else if(screenSelect==7) { //dead scene
				for(int i=0; i<dead.getButtons().length; i++) {
					if(touches(click.x, click.y, dead.getButtons()[i].getHit())) {
						dead.getButtons()[i].setClickDown(true);
						touch=true;
					}
				}
			} else if(screenSelect==6) { //win screen
				if(touches(click.x, click.y, winny.getNext().getHit())) {
					winny.getNext().setClickDown(true);
					touch=true;
				}
			}
			if(click.released) {
				click.setClicked(false);
				if(touch) {
					if(screenSelect==0) { //start screen
						if(touches(click.x, click.y, intro.getStart().getHit())&&touch){
							intro.getStart().setClickDown(false);
							screenSelect=(intro.getStart().getStageNum());
							touch=false;
						} else if(touches(click.x, click.y, intro.getDemo().getHit())&&touch) {
							intro.getStart().setClickDown(false);
							screenSelect=(intro.getDemo().getStageNum());
							touch=false;
						}
					} else if(screenSelect==9||screenSelect==8) { //level select
						for (int i = 0; i < levels.getButtons().length; i++) {
							if (touches(click.x, click.y, levels.getButtons()[i].getHit())&&touch) {
								levels.getButtons()[i].setClickDown(false);
									screenSelect=(levels.getButtons()[i].getStageNum());
									switch(screenSelect){
									case 1:
										stage = new Stage1(this, player);
										
										break;
									case 2:
										stage = new Stage2(this, player);
										
										break;
									case 3:
										stage = new Stage3(this, player);
										
										break;
									case 4:
										stage = new Stage4(this, player);
										
										break;
									case 5:
										stage = new Stage5(this, player);
										
										break;
									}
									
									try {
										Thread.sleep(1000);
									} catch (InterruptedException e) {
										// TODO Auto-generated catch block
										e.printStackTrace();
									}
									playMusic(screenSelect-1);
//									this.setAttackCooldownChecker(0);
//									this.setBossAttackCooldownChecker(0);
//									this.setInvincibilityFrames(0);
//									this.setShieldTimer(0);
//									this.setPowerUpTimer(0);
//									this.setLaserTimer(0);
//									this.setBossCounter(0);
//									this.setOverallTimer(0);
//									deathTimer=0;
//									this.setAttacking(false);
//									this.setBossAttacking(false);
//									this.setHasBossAttacks(true);
//									this.setBossDead(false);
									attackNum = 0;
									bossAttackNum = 0;
									attackCooldownSteps = Math.abs((attackCooldown-minAttackCooldown)/5);
									endIFrames = false;
									
									touch=false;
									// go to screen/stage of button pressed
							}
						}
					} else if(screenSelect==7) { //death
						for(int i=0; i<dead.getButtons().length; i++) {
							if(touches(click.x, click.y, dead.getButtons()[i].getHit())) {
								dead.getButtons()[i].setClickDown(false);
								screenSelect=dead.getButtons()[i].getStageNum();
								touch=false;
							}
						}
					} else if (screenSelect==6) { //win
						if(touches(click.x,click.y, winny.getNext().getHit())) {
							winny.getNext().setClickDown(false);
							screenSelect=winny.getNext().getStageNum();
							touch=false;
						}
					}
				}
			}
		}
	}
	//registers keyPresses and buttons
	private boolean touches(int x, int y, int[] hitbox) {
		if (x >= hitbox[0] && x <= hitbox[0] + hitbox[2]) {
			if (y >= hitbox[1] && y <= hitbox[1] + hitbox[3]) {
				return true;
			}
		}
		return false;
	}
	
	//cooldown method
	private void cooldown() {
		endIFrames = true;
//		if(invincibilityFrames<5&&!player.isInvincible()) {
//			player.setDirection("Dam" + player.getLeftRight());
//		}
		if(invincibilityFrames>=30) {
			endIFrames = false;
		}
	}
	//for fall attacks. Makes sure they work
	private void fallAttack(BufferedImage image) {
		if(!rainActivated) {
			for(int i=0; i<((FallAttack) attacks.get(attackNum)).getNumObj(); i++) {
				rain.add(new FallAttack(this, image, 1280/((FallAttack) attacks.get(attackNum)).getNumObj()*i, ((FallAttack) attacks.get(attackNum)).getNumObj()*i));
			}
			rainActivated=true;
		}
		for(int i=rain.size()-1; i>=0; i--) { //update position of objects
			rain.get(i).update();
			rainRemover = false;
			if(rain.get(i).touch(player) && !player.isInvincible()) {
				if(!endIFrames) {
					player.setHealth(player.getHealth() - attacks.get(attackNum).getDamage());
					tookDamage = true;
					invincibilityFrames = 0;
					rainRemover = true;
				}
				cooldown();
				
			}
			for(int j=0; j<stationaryEntities.size(); j++) {
				if(rain.get(i).touch(stationaryEntities.get(j))) {
					rainRemover = true;
				}
			}
			if(rain.get(i).getY()+80>=720 || rainRemover) {
				rain.remove(i);
			}

		}
		if(rain.size()==0) {
			rainActivated=false;
			this.setAttackCooldownChecker(0);
			this.setAttacking(false);
		}
		
	}
	//does power Ups
	private void powerUpActivation() {
		boolean anyActivated=false;
		for(PowerUp p:powerups) {
			if(p.isActivate()) {
				anyActivated=true;
			}
		}
		if(!anyActivated&&powerUpTimer>=60*timeBetweenPowerups) {
			powerups.get((int)(Math.random()*powerups.size())).setActivate(true); //if no powerups are currently activated then send one out
		}
		for(int i=0;i<powerups.size(); i++) {
			powerups.get(i).update();
		}
	}
	//paint component: draws screen
	public void paintComponent(Graphics g) {
		super.paintComponent(g);

		Graphics2D g2 = (Graphics2D)g;
		
		if(screenSelect>=1&&screenSelect<=5) {
		gamePaintComponent(g2);
		} else if(screenSelect==0) {
			startScreenPaint(g2);
		} else if(screenSelect==8||screenSelect==9) {
			levelSelectPaint(g2);
		} else if(screenSelect==7) {
			deathAnimPaint(g2);
		} else if(screenSelect==6) {
			winScreenPaint(g2);
		}
		
		g2.dispose();
	}
	//whats called when game is running
	private void gamePaintComponent(Graphics2D g2) {
		g2.drawImage(bg, 0, 0, 1280, 720, null);
		
		if(hasBossAttacks && isBossAttacking) {
			bossAttacks.get(bossAttackNum).draw(g2);
		}
		
		for(int i=0; i<stationaryEntities.size(); i++) {
			stationaryEntities.get(i).draw(g2);
		}
		for(int i=0; i<movingEntities.size(); i++) {
			movingEntities.get(i).draw(g2);
		}
		if(isAttacking) {
			if(attacks.get(attackNum) instanceof FallAttack) {
				for(int i=0; i<rain.size(); i++) { //update position of objects
					rain.get(i).draw(g2);
				}
			}else
				attacks.get(attackNum).draw(g2);
		}

		if(player.isInvincible()) {
			g2.setColor(Color.black);
			g2.fillRect(5, 45, 60, 20);
			g2.setColor(Color.green);
			g2.fillRect(10, 50, (int)((5-(1.0*shieldTimer/60))*10), 10);
		}
	}
	//each of these are the specific title screens
	private void startScreenPaint(Graphics2D g2) {
		intro.draw(g2); //fix to make draw start screen
	}
	
	private void levelSelectPaint(Graphics2D g2) {
		levels.draw(g2);
	}
	
	private void deathAnimPaint(Graphics2D g2) {
		dead.draw(g2);
	}
	
	private void winScreenPaint(Graphics2D g2) {
		winny.draw(g2);
	}
	//loops music
	public void playMusic(int i) {
		sound.setFile(i);
		sound.play();
		sound.loop();
	}
	//stops music
	public void stopMusic() {
		sound.stop();
	}
	//plays music once
	public void playSE(int i) {
		sound.setFile(i);
		sound.play();
	}
	//mouse class
	private class mouser extends MouseAdapter{

		int x=-3000; int y=-3000;
		boolean released=false, clicked=false;
		public void mousePressed(MouseEvent m) {
			x=m.getX();
			y=m.getY();
			released=false;
			clicked=true;
		}
		
		public void mouseReleased(MouseEvent m) {
			released=true;
		}
		
		public void setClicked(boolean what) {
			clicked=what;
		}
	
	}

	public Thread getGameThread() {
		return gameThread;
	}
	
	public void setGameThread(Thread gameThread) {
		this.gameThread = gameThread;
	}


	public KeyHandler getKeyH() {
		return keyH;
	}


	public void setKeyH(KeyHandler keyH) {
		this.keyH = keyH;
	}


	public Player getPlayer() {
		return player;
	}


	public void setPlayer(Player player) {
		this.player = player;
	}

	public int getScale() {
		return scale;
	}


	public void setScale(int scale) {
		this.scale = scale;
	}


	public int getScreenWidth() {
		return screenWidth;
	}


	public void setScreenWidth(int screenWidth) {
		this.screenWidth = screenWidth;
	}


	public int getScreenLength() {
		return screenLength;
	}


	public void setScreenLength(int screenLength) {
		this.screenLength = screenLength;
	}


	public int getFPS() {
		return FPS;
	}


	public void setFPS(int fPS) {
		FPS = fPS;
	}


	public  ArrayList<Entity> getStationaryEntities() {
		return stationaryEntities;
	}


	public  void setStationaryEntities(ArrayList<Entity> stationaryEntities) {
		this.stationaryEntities = stationaryEntities;
	}


	public  ArrayList<Entity> getMovingEntities() {
		return movingEntities;
	}


	public  void setMovingEntities(ArrayList<Entity> movingEntities) {
		this.movingEntities = movingEntities;
	}


	public  ArrayList<Attack> getAttacks() {
		return attacks;
	}


	public  void setAttacks(ArrayList<Attack> attacks) {
		this.attacks = attacks;
	}


	public boolean isAttacking() {
		return isAttacking;
	}


	public void setAttacking(boolean isAttacking) {
		this.isAttacking = isAttacking;
	}


	public int getAttackCooldownChecker() {
		return attackCooldownChecker;
	}


	public void setAttackCooldownChecker(int attackCooldownChecker) {
		this.attackCooldownChecker = attackCooldownChecker;
	}


	public int getAttackCooldown() {
		return attackCooldown;
	}


	public void setAttackCooldown(int frameCooldown) {
		this.attackCooldown = frameCooldown;
	}


	public  ArrayList<PowerUp> getPowerups() {
		return powerups;
	}


	public  void setPowerups(ArrayList<PowerUp> powerups) {
		this.powerups = powerups;
	}


//	public Health getHealth() {
//		return health;
//	}
//
//
//	public void setHealth(Health health) {
//		this.health = health;
//	}
//
//
//	public Shield getShield() {
//		return shield;
//	}
//
//
//	public void setShield(Shield shield) {
//		this.shield = shield;
//	}


	public int getPowerUpTimer() {
		return powerUpTimer;
	}


	public void setPowerUpTimer(int powerUpTimer) {
		this.powerUpTimer = powerUpTimer;
	}


	public int getTimeBetweenPowerups() {
		return timeBetweenPowerups;
	}


	public void setTimeBetweenPowerups(int timeBetweenPowerups) {
		this.timeBetweenPowerups = timeBetweenPowerups;
	}


	public int getLaserTimer() {
		return laserTimer;
	}


	public void setLaserTimer(int laserTimer) {
		this.laserTimer = laserTimer;
	}


	public double getLaserDelay() {
		return laserDelay;
	}


	public void setLaserDelay(double laserDelay) {
		this.laserDelay = laserDelay;
	}


	public int getShieldTimer() {
		return shieldTimer;
	}


	public void setShieldTimer(int shieldTimer) {
		this.shieldTimer = shieldTimer;
	}


	public int getInvincibilityFrames() {
		return invincibilityFrames;
	}


	public void setInvincibilityFrames(int invincibilityFrames) {
		this.invincibilityFrames = invincibilityFrames;
	}


	public boolean isEndIFrames() {
		return endIFrames;
	}


	public void setEndIFrames(boolean endIFrames) {
		this.endIFrames = endIFrames;
	}


	public boolean isHasShield() {
		return hasShield;
	}


	public void setHasShield(boolean hasShield) {
		this.hasShield = hasShield;
	}


	public BufferedImage getBg() {
		return bg;
	}


	public void setBg(BufferedImage bg) {
		this.bg = bg;
	}


	public boolean isTookDamage() {
		return tookDamage;
	}


	public void setTookDamage(boolean tookDamage) {
		this.tookDamage = tookDamage;
	}


	public ArrayList<FallAttack> getRain() {
		return rain;
	}


	public void setRain(ArrayList<FallAttack> rain) {
		this.rain = rain;
	}


	public boolean isRainRemover() {
		return rainRemover;
	}


	public void setRainRemover(boolean rainRemover) {
		this.rainRemover = rainRemover;
	}


	public boolean isRainActivated() {
		return rainActivated;
	}


	public void setRainActivated(boolean rainActivated) {
		this.rainActivated = rainActivated;
	}


	public int getBossCounter() {
		return bossCounter;
	}


	public void setBossCounter(int bossCounter) {
		this.bossCounter = bossCounter;
	}


	public Stage getStage() {
		return stage;
	}


	public void setStage(Stage stage) {
		this.stage = stage;
	}


	public ArrayList<Attack> getBossAttacks() {
		return bossAttacks;
	}


	public void setBossAttacks(ArrayList<Attack> bossAttacks) {
		this.bossAttacks = bossAttacks;
	}


	public int getOverallTimer() {
		return overallTimer;
	}


	public void setOverallTimer(int overallTimer) {
		this.overallTimer = overallTimer;
	}


	public int getMinAttackCooldown() {
		return minAttackCooldown;
	}


	public void setMinAttackCooldown(int minAttackCooldown) {
		this.minAttackCooldown = minAttackCooldown;
	}


	public boolean isBossHit() {
		return bossHit;
	}


	public void setBossHit(boolean bossHit) {
		this.bossHit = bossHit;
	}


	public int getAttackCooldownSteps() {
		return attackCooldownSteps;
	}


	public void setAttackCooldownSteps(int attackCooldownSteps) {
		this.attackCooldownSteps = attackCooldownSteps;
	}


	public int getAttackNum() {
		return attackNum;
	}


	public void setAttackNum(int attackNum) {
		this.attackNum = attackNum;
	}


	public int getBossAttackNum() {
		return bossAttackNum;
	}


	public void setBossAttackNum(int bossAttackNum) {
		this.bossAttackNum = bossAttackNum;
	}


	public int getBossAttackCooldown() {
		return bossAttackCooldown;
	}


	public void setBossAttackCooldown(int bossAttackCooldown) {
		this.bossAttackCooldown = bossAttackCooldown;
	}


	public int getBossAttackCooldownChecker() {
		return bossAttackCooldownChecker;
	}


	public void setBossAttackCooldownChecker(int bossAttackCooldownChecker) {
		this.bossAttackCooldownChecker = bossAttackCooldownChecker;
	}


	public boolean isBossAttacking() {
		return isBossAttacking;
	}


	public void setBossAttacking(boolean isBossAttacking) {
		this.isBossAttacking = isBossAttacking;
	}


	public int getScreenSelect() {
		return screenSelect;
	}


	public void setScreenSelect(int screenSelect) {
		this.screenSelect = screenSelect;
	}


	public int getMouseX() {
		return mouseX;
	}


	public void setMouseX(int mouseX) {
		this.mouseX = mouseX;
	}


	public int getMouseY() {
		return mouseY;
	}


	public void setMouseY(int mouseY) {
		this.mouseY = mouseY;
	}

	public mouser getClick() {
		return click;
	}

	public void setClick(mouser click) {
		this.click = click;
	}

	public startScreen getIntro() {
		return intro;
	}

	public void setIntro(startScreen intro) {
		this.intro = intro;
	}

	public levelSelect getLevels() {
		return levels;
	}

	public void setLevels(levelSelect levels) {
		this.levels = levels;
	}

	public deathAnim getDead() {
		return dead;
	}

	public void setDead(deathAnim dead) {
		this.dead = dead;
	}

	public boolean isHasBossAttacks() {
		return hasBossAttacks;
	}

	public void setHasBossAttacks(boolean hasBossAttacks) {
		this.hasBossAttacks = hasBossAttacks;
	}

	public int getDeathTimer() {
		return deathTimer;
	}

	public void setDeathTimer(int deathTimer) {
		this.deathTimer = deathTimer;
	}

	public boolean isBossDead() {
		return bossDead;
	}

	public void setBossDead(boolean bossDead) {
		this.bossDead = bossDead;
	}
	
	
	
	
	
	
	
	
	

}