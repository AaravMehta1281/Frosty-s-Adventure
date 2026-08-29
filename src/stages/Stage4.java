package stages;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import attacks.BranchAttack;
import attacks.EnemyCaller;
import attacks.FallAttack;
import attacks.Missile;
import attacks.SpikyPlatform;
import attacks.SweepAttack;
import bosses.NinjaBoss;
import bosses.TreeBoss;
import entity.Health;
import entity.Platform;
import entity.Player;
import entity.Shield;
import main.GamePanel;

public class Stage4 extends Stage{

	private BufferedImage plat1;
	Health health;
	Shield shield;
	
	
	public Stage4(GamePanel gameP, Player pl) {
		this.gp = gameP; this.player=pl;
		Health health = new Health(gp);
		Shield shield = new Shield(gp);
		getImages();
		gp.setBg(bg);
//		sE.add(new Platform(150, 470, 192, plat2)); sE.add(new Platform(420, 315, 192, plat1)); sE.add(new Platform(700, 470, 192, plat2));
		sE.add(new Platform(95, 490, 224, plat1)); sE.add(new Platform(386, 340, 224, plat1)); sE.add(new Platform(677, 340, 224, plat1)); sE.add(new Platform(968, 490, 224, plat1));
		mE.add(player);
		mE.add(health); mE.add(shield); 
		mE.add(new NinjaBoss(gp));
		p.add(shield); p.add(health);
		a.add(new SweepAttack(gp, sweepAttack)); 
		a.add(new Missile(gp)); 
		a.add(new FallAttack(gp, fallAttack, 0, 8));
		a.add(new FallAttack(gp, fallAttack, 0, 10));
		a.add(new FallAttack(gp, fallAttack, 0, 4));
		bA.add(new EnemyCaller(gp));
		bA.add(new SpikyPlatform(gp));
		getStageValues();
		implement();
	}
	
	private void getImages() {
		try {
			bg=ImageIO.read(getClass().getResourceAsStream("/levels/Japaneese.jpg"));
			sweepAttack=ImageIO.read(getClass().getResourceAsStream("/stage4/Wave.png"));
			fallAttack=ImageIO.read(getClass().getResourceAsStream("/stage4/Dagger.png"));
			plat1=ImageIO.read(getClass().getResourceAsStream("/stage4/japanPlat.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void getStageValues() { //mess with these
		gp.setTimeBetweenPowerups(25);
		gp.setAttackCooldown(100);
		gp.setMinAttackCooldown(50);
		gp.setBossAttackCooldown(150);
	}
}
