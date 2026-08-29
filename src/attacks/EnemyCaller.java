package attacks;

import java.awt.Graphics2D;

import entity.Attack;
import entity.Enemy;
import main.GamePanel;

public class EnemyCaller extends Attack{
	private GamePanel gp;
	private Enemy e;
	private boolean addEnemy;
	
	public EnemyCaller(GamePanel gp) {
		this.gp = gp;
		reset();
		
	}
	public void reset() {
		hit = new int[] {0,0,0,0};
		addEnemy=true;
//		e = new Enemy((int)(Math.random()*2), 15, 6, gp);
		e = new Enemy((int)(Math.random()*2+1), 15, 6, gp);
//		System.out.println(counter);
		
	}
	
	@Override
	public void draw(Graphics2D g2) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void update() {
//		System.out.println(counter);
		if(addEnemy) {
			addEnemy=false;
			gp.getMovingEntities().add(e);
		}
		if(e.getHealth()<=0 || e.getX()>1400 || e.getX()<-300) {
			gp.setBossAttackCooldownChecker(0);
			gp.setBossAttacking(false);
			reset();
		}
		
		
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



}
