package stages;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

import entity.Attack;
import entity.Entity;
import entity.Player;
import entity.PowerUp;
import main.GamePanel;

public abstract class Stage {
	protected ArrayList<Entity> sE = new ArrayList<Entity>(); //stationaryEntites
	protected ArrayList<Entity> mE = new ArrayList<Entity>(); //movingEntities
	protected ArrayList<Attack> a = new ArrayList<Attack>(); //attacks
	protected ArrayList<Attack> bA = new ArrayList<Attack>(); //boss attacks
	protected ArrayList<PowerUp> p = new ArrayList<PowerUp>(); //powerups
	protected BufferedImage bg, sweepAttack, fallAttack;
	protected GamePanel gp; //gamePanel
	protected Player player;
	public void implement() {
		gp.setStationaryEntities(sE);
		gp.setMovingEntities(mE);
		gp.setAttacks(a);
		gp.setBossAttacks(bA);
		gp.setPowerups(p);
		player.setDefaultValues();
		
		
		gp.setAttackCooldownChecker(0);
		gp.setBossAttackCooldownChecker(0);
		gp.setInvincibilityFrames(0);
		gp.setShieldTimer(0);
		gp.setPowerUpTimer(0);
		gp.setLaserTimer(0);
		gp.setBossCounter(0);
		gp.setOverallTimer(0);
		gp.deathTimer=0;
		gp.setAttacking(false);
		gp.setHasBossAttacks(true);
		gp.setBossDead(false);
	}

	public ArrayList<Entity> getsE() {
		return sE;
	}

	public void setsE(ArrayList<Entity> sE) {
		this.sE = sE;
	}

	public ArrayList<Entity> getmE() {
		return mE;
	}

	public void setmE(ArrayList<Entity> mE) {
		this.mE = mE;
	}

	public ArrayList<Attack> getA() {
		return a;
	}

	public void setA(ArrayList<Attack> a) {
		this.a = a;
	}

	public ArrayList<PowerUp> getP() {
		return p;
	}

	public void setP(ArrayList<PowerUp> p) {
		this.p = p;
	}

	public BufferedImage getBg() {
		return bg;
	}

	public void setBg(BufferedImage bg) {
		this.bg = bg;
	}

	public BufferedImage getSweepAttack() {
		return sweepAttack;
	}

	public void setSweepAttack(BufferedImage sweepAttack) {
		this.sweepAttack = sweepAttack;
	}

	public BufferedImage getFallAttack() {
		return fallAttack;
	}

	public void setFallAttack(BufferedImage fallAttack) {
		this.fallAttack = fallAttack;
	}

	public GamePanel getGp() {
		return gp;
	}

	public void setGp(GamePanel gp) {
		this.gp = gp;
	}
	
}
