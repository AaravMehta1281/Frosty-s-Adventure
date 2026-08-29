package entity;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import main.GamePanel;

public class Shield extends PowerUp{
	private BufferedImage image;
	private boolean go; //if powerup is falling/in use
	private static int shieldTime; //shield duration in seconds

	public Shield(GamePanel g) {
		gp = g;
		x=-100;
		y=-100;
		go=false;
		shieldTime=5;
		try {
			image=ImageIO.read(getClass().getResourceAsStream("/PowerUps/ShieldIcon.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		setHitbox(x+25,y+25,hitWidth, hitHeight);
	}
	
	
	public void used() {
		super.used();
		go=false;
		activate=false;
		setHitbox(x+25,y+25,hitWidth, hitHeight);
	}
	
	
	@Override
	public void draw(Graphics2D g2) {
		// TODO Auto-generated method stub
		g2.drawImage(image, x, y, 100, 100, null);
		g2.setColor(Color.RED);
		g2.setStroke(new BasicStroke(5));
		g2.drawRect(hit[0], hit[1], hit[2], hit[3]);
	}

	@Override
	public void update() {
		// TODO Auto-generated method stub
		if(activate) {
			if(!go) {
				x=(int)((Math.random()*1280)-hit[2]-25);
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
			if(y>670-hit[3]-25) {
				y=670-hit[3]-25;
			}
		}
		setHitbox(x+25,y+25,hitWidth, hitHeight);
	}

	public static int getShieldTime() {
		return shieldTime;
	}

	public void setShieldTime(int shieldTime) {
		Shield.shieldTime = shieldTime;
	}

}
