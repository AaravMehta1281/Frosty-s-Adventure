package entity;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;

public class Health extends PowerUp{
	
	private BufferedImage image;
	private boolean go; 
	private int healthBoost;
	
	public Health(GamePanel g) {
		gp = g;
		activate=false;
		go=false;
		y=-70;
		x=-70;
		healthBoost=25;
		setHitbox(x,y,hitWidth, hitHeight);
		try {
			image=ImageIO.read(getClass().getResourceAsStream("/PowerUps/HealthIcon.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		};
	}
	
	public void used() {
		super.used();
		go=false;
		activate=false;
		setHitbox(x,y,hitWidth, hitHeight);
	}
	
	@Override
	public void draw(Graphics2D g2) {
		g2.drawImage(image, x, y, 50, 50, null);
		g2.setColor(Color.RED);
		g2.setStroke(new BasicStroke(5));
		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		if(activate) {
			if(!go) {
				x=(int)((Math.random()*1280)-hit[2]); //make sure x and y values work, not sure because just put in numbers
				go=true;
			}
			boolean touchingPlatform=false;
			for(int i=0; i<gp.getStationaryEntities().size(); i++) {
				if(this.touch(gp.getStationaryEntities().get(i), 3)) {
					touchingPlatform=true;
				}
			}
			if(!touchingPlatform) {
			y++;
			}
			if(y>670-hit[3]) {
				y=670-hit[3];
			}
			setHitbox(x,y,hitWidth, hitHeight);
		}
	}



	public int getHealthBoost() {
		return healthBoost;
	}



	public void setHealthBoost(int healthBoost) {
		this.healthBoost = healthBoost;
	}



}
