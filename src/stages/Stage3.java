package stages;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import attacks.BranchAttack;
import attacks.CactusAttack;
import attacks.EnemyCaller;
import attacks.FallAttack;
import attacks.Meteor;
import attacks.Missile;
import attacks.SpikyPlatform;
import attacks.SweepAttack;
import bosses.SnakeBoss;
import bosses.Snowman;
import bosses.TreeBoss;
import entity.Enemy;
import entity.Health;
import entity.Platform;
import entity.Player;
import entity.Shield;
import main.GamePanel;

public class Stage3 extends Stage{
	
	private BufferedImage plat1, plat2;

	
	public Stage3(GamePanel gameP, Player pl) {
		this.gp = gameP; this.player=pl;
		Health health = new Health(gp);
		Shield shield = new Shield(gp);
		getImages();
		gp.setBg(bg);												
		sE.add(new Platform(166, 430, 224, plat1)); sE.add(new Platform(529, 470, 224, plat2)); sE.add(new Platform(891, 430, 224, plat1));
		mE.add(player);
		mE.add(health); mE.add(shield); 
		mE.add(new SnakeBoss(gp, 0)); mE.add(new SnakeBoss(gp, 1));
		p.add(shield); p.add(health);
		a.add(new SweepAttack(gp, sweepAttack)); 
		a.add(new Missile(gp)); 
		a.add(new FallAttack(gp, fallAttack, 0, 12));
		bA.add(new EnemyCaller(gp));
		bA.add(new CactusAttack(gp));
		getStageValues();
		implement();
		
	}
	
	public void getImages() {
		
		try {
			//renders all images
			bg = ImageIO.read(getClass().getResourceAsStream("/levels/Desert.jpg"));
			sweepAttack = ImageIO.read(getClass().getResourceAsStream("/stage3/Sand.png"));
			fallAttack = ImageIO.read(getClass().getResourceAsStream("/stage3/Stalagtite.png"));
			plat1=ImageIO.read(getClass().getResourceAsStream("/stage3/DesertPlatform1.png"));
			plat2=ImageIO.read(getClass().getResourceAsStream("/stage3/DesertPlatform2.png"));
			
		} catch (IOException e) {
			e.printStackTrace();
		}

	}
	
	public void getStageValues() {
		gp.setTimeBetweenPowerups(30);
		gp.setAttackCooldown(100);
		gp.setMinAttackCooldown(75);
		gp.setBossAttackCooldown(160);
	}


	
	

	
	
}
