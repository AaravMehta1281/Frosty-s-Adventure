package entity;

public abstract class Character extends Entity{
	public int health, speed, spriteCount = 0, spriteNum = 1;



	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	public int getSpriteCount() {
		return spriteCount;
	}

	public void setSpriteCount(int spriteCount) {
		this.spriteCount = spriteCount;
	}

	public int getSpriteNum() {
		return spriteNum;
	}

	public void setSpriteNum(int spriteNum) {
		this.spriteNum = spriteNum;
	}

}