package bosses;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

import entity.Character;
import main.GamePanel;

public abstract class Boss extends Character{
	protected boolean run;
	protected GamePanel gp;
	protected int damage, scale, counter;
	protected int maxHealth;
	protected int direction;
	
	public void drawHealth(Graphics2D g2) {
		g2.setColor(Color.black);
		g2.fillRect(1280-215, 5, 210, 30);
		g2.setColor(Color.red);
		g2.fillRect(1280-210+(200-health*200/maxHealth), 10, health*200/maxHealth, 20);
	}


	public int getDirection() {
		return direction;
	}

	public void setDirection(int direction) {
		this.direction = direction;
	}


	public boolean isRun() {
		return run;
	}


	public void setRun(boolean run) {
		this.run = run;
	}


	public GamePanel getGp() {
		return gp;
	}


	public void setGp(GamePanel gp) {
		this.gp = gp;
	}


	public int getDamage() {
		return damage;
	}


	public void setDamage(int damage) {
		this.damage = damage;
	}


	public int getScale() {
		return scale;
	}


	public void setScale(int scale) {
		this.scale = scale;
	}


	public int getCounter() {
		return counter;
	}


	public void setCounter(int counter) {
		this.counter = counter;
	}


	public int getMaxHealth() {
		return maxHealth;
	}


	public void setMaxHealth(int maxHealth) {
		this.maxHealth = maxHealth;
	}
	
	
	
}
