package stages;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import attacks.BranchAttack;
import attacks.FallAttack;
import attacks.Meteor;
import attacks.Missile;
import attacks.SpikyPlatform;
import attacks.SweepAttack;
import bosses.Snowman;
import bosses.TreeBoss;
import entity.Enemy;
import entity.Health;
import entity.Platform;
import entity.Player;
import entity.Shield;
import main.GamePanel;

public class Stage2 extends Stage{
	
	private BufferedImage plat1, plat2;

	
	public Stage2(GamePanel gameP, Player pl) {
		this.gp = gameP; this.player=pl;
		Health health = new Health(gp);
		Shield shield = new Shield(gp);
		getImages();
		gp.setBg(bg);
//		sE.add(new Platform(118, 490, 192, plat1)); sE.add(new Platform(404, 340, 192, plat2)); sE.add(new Platform(690, 340, 192, plat2)); sE.add(new Platform(976, 490, 192, plat1));													
		sE.add(new Platform(95, 490, 224, plat1)); sE.add(new Platform(386, 340, 224, plat2)); sE.add(new Platform(677, 340, 224, plat2)); sE.add(new Platform(968, 490, 224, plat1));
		mE.add(player);
		mE.add(health); mE.add(shield); 
		mE.add(new TreeBoss(gp));
		p.add(shield); p.add(health);
		a.add(new SweepAttack(gp, sweepAttack)); 
		a.add(new Missile(gp)); 
		a.add(new FallAttack(gp, fallAttack, 0, 8));
		bA.add(new BranchAttack(gp));
		bA.add(new SpikyPlatform(gp));
		getStageValues();
		implement();
		
	}
	
	public void getImages() {
		
		try {
			//renders all images
			bg = ImageIO.read(getClass().getResourceAsStream("/levels/forest.png"));
			sweepAttack = ImageIO.read(getClass().getResourceAsStream("/stage2/Sludgewave.png"));
			fallAttack = ImageIO.read(getClass().getResourceAsStream("/stage2/log.png"));
			plat1=ImageIO.read(getClass().getResourceAsStream("/stage2/forestPlat2.png"));
			plat2=ImageIO.read(getClass().getResourceAsStream("/stage2/forestPlat1.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	public void getStageValues() {
		gp.setTimeBetweenPowerups(18);
		gp.setAttackCooldown(115);
		gp.setMinAttackCooldown(90);
		gp.setBossAttackCooldown(180);

	}


	
	

	
	
}
