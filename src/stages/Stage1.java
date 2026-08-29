package stages;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import attacks.FallAttack;
import attacks.Meteor;
import attacks.Missile;
import attacks.SweepAttack;
import bosses.Snowman;
import entity.Enemy;
import entity.Health;
import entity.Platform;
import entity.Player;
import entity.Shield;
import main.GamePanel;

public class Stage1 extends Stage{
	
	private BufferedImage plat1, plat2, snowball1, snowball2;

	
	public Stage1(GamePanel gameP, Player pl) {
		this.gp = gameP; this.player=pl;
		Health health = new Health(gp);
		Shield shield = new Shield(gp);
		getImages();
		gp.setBg(bg);
		sE.add(new Platform(118, 490, 192, plat1)); sE.add(new Platform(404, 340, 192, plat2)); sE.add(new Platform(690, 340, 192, plat2)); sE.add(new Platform(976, 490, 192, plat1));	
		mE.add(player);
		mE.add(health); mE.add(shield); 
		mE.add(new Snowman(gp));
		p.add(shield); p.add(health);
		a.add(new SweepAttack(gp, sweepAttack)); 
		a.add(new Missile(gp)); 
		a.add(new FallAttack(gp, fallAttack, 0, 8));
		bA.add(new Meteor(gp,snowball1,snowball2));

		getStageValues();
		implement();
		
	}
	
	public void getImages() {
		
		try {
			//renders all images
			bg = ImageIO.read(getClass().getResourceAsStream("/levels/Ice.jpg"));
			sweepAttack = ImageIO.read(getClass().getResourceAsStream("/stage1/Avalanch.png"));
			fallAttack = ImageIO.read(getClass().getResourceAsStream("/stage1/icicle.png"));
			plat1=ImageIO.read(getClass().getResourceAsStream("/stage1/IcePlatform1.png"));
			plat2=ImageIO.read(getClass().getResourceAsStream("/stage1/IcePlatform2.png"));
			snowball1 = ImageIO.read(getClass().getResourceAsStream("/stage1/snowballL1.png"));
			snowball2 = ImageIO.read(getClass().getResourceAsStream("/stage1/snowballL2.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	public void getStageValues() {
		gp.setTimeBetweenPowerups(10);
		gp.setAttackCooldown(150);
		gp.setMinAttackCooldown(120);
		gp.setBossAttackCooldown(210);

	}


	
	

	
	
}
