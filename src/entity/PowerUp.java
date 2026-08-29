package entity;

import main.GamePanel;

public abstract class PowerUp extends Entity{

	protected int hitWidth=50; //change so that hitbox is right size
	protected int hitHeight=50;
	protected boolean activate;
	protected GamePanel gp;
	
	
	public void setHitbox(int x, int y, int w, int h) {
		// TODO Auto-generated method stub
		hit=new int[4];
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
	
	public void used() {
		x=-100;
		y=-100;
	}

	public boolean isActivate() {
		return activate;
	}

	public void setActivate(boolean activate) {
		this.activate = activate;
	}
	
	
}
