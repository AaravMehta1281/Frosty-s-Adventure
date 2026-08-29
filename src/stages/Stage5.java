package stages;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import attacks.EnemyCaller;
import attacks.FallAttack;
import attacks.Missile;
import attacks.QuickLaser;
import attacks.SweepAttack;
import attacks.TractorBeam;
import bosses.UFO;
import entity.Health;
import entity.Platform;
import entity.Player;
import entity.Shield;
import main.GamePanel;

public class Stage5 extends Stage{
	private BufferedImage plat1;
	private UFO ufo;
	Health health;
	Shield shield;
	
	
	public Stage5(GamePanel gameP, Player pl) {
		this.gp = gameP; this.player=pl; ufo = new UFO(gp);
		Health health = new Health(gp);
		Shield shield = new Shield(gp);
		getImages();
		gp.setBg(bg);
//		sE.add(new Platform(150, 470, 192, plat2)); sE.add(new Platform(420, 315, 192, plat1)); sE.add(new Platform(700, 470, 192, plat2));
		sE.add(new Platform(875, 275, 585, null)); 
//		sE.add(new Platform(-50, 365, 448, plat1));
		mE.add(player);
		mE.add(health); mE.add(shield); 
		mE.add(ufo);
		p.add(shield); p.add(health);
		a.add(new SweepAttack(gp, sweepAttack)); 
		a.add(new Missile(gp)); 
		a.add(new FallAttack(gp, fallAttack, 0, 6));
		bA.add(new EnemyCaller(gp));
		bA.add(new TractorBeam(gp, ufo));
		bA.add(new QuickLaser(gp, ufo));
		getStageValues();
		implement();
	}
	
	private void getImages() {
		try {
			bg=ImageIO.read(getClass().getResourceAsStream("/levels/Alien.jpg"));
			sweepAttack=ImageIO.read(getClass().getResourceAsStream("/stage5/ToxicSludge.png"));
			fallAttack=ImageIO.read(getClass().getResourceAsStream("/stage5/Energyball.png"));
			plat1=ImageIO.read(getClass().getResourceAsStream("/stage5/alienPlat.png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void getStageValues() { //mess with these
		gp.setTimeBetweenPowerups(40);
		gp.setAttackCooldown(70);
		gp.setMinAttackCooldown(45);
		gp.setBossAttackCooldown(130);
	}
}