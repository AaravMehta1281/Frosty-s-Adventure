package entity;

import java.util.ArrayList;

public abstract class Attack extends Entity {
	
	//gives all attacks a damage and a speed
	public int damage;
	public int speed;

	public boolean throughMap;
	
//	public void reset() {
//		
//	}

	public int getDamage() {
		return damage;
	}

	public void setDamage(int damage) {
		this.damage = damage;
	}

	public int getSpeed() {
		return speed;
	}

	public void setSpeed(int speed) {
		this.speed = speed;
	}

	public boolean isThroughMap() {
		return throughMap;
	}

	public void setThroughMap(boolean throughMap) {
		this.throughMap = throughMap;
	}
	
	

	
//	public void showHit(ArrayList<Entity> b) {
//		for(int i=0; i<b.size(); i++) {
//			Entity e=b.get(i);
//			if(isTouching(e, x, y)) {
//				if(e instanceof Character) {
//					((Character) e).setHealth(((Character) e).getHealth()-damage);
//				} else if(e instanceof mapElement&&!throughMap) {
//					allThings.remove(i);
//				}
//			}
//		}
//	}
//	
	

}