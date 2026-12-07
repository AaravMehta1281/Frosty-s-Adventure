package main;

import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Sound {
	Clip clip;
	URL soundURL[] = new URL[30];
	
	public Sound() {
		soundURL[0] = getClass().getResource("/Sound/Stage1.wav");
		soundURL[1] = getClass().getResource("/Sound/Stage2.wav");
		soundURL[2] = getClass().getResource("/Sound/Stage3.wav");
		soundURL[3] = getClass().getResource("/Sound/Stage4.wav");
		soundURL[4] = getClass().getResource("/Sound/Stage5.wav");
		soundURL[5] = getClass().getResource("/Sound/DeathSound.wav");
		soundURL[6] = getClass().getResource("/Sound/WinSound.wav");
		
		
	}
	
	public void setFile(int i) {
		
			// release the previous clip so audio resources don't pile up
			if(clip != null) {
				clip.stop();
				clip.close();
				clip = null;
			}
			try {
				AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
				clip = AudioSystem.getClip();
				clip.open(ais);
			} catch (Exception e) {
				e.printStackTrace();
				clip = null;
			}
	}
	public void play() {
		if(clip != null)
			clip.start();
	}

	public void loop() {
		if(clip != null)
			clip.loop(Clip.LOOP_CONTINUOUSLY);
	}

	public void stop() {
		if(clip != null)
			clip.stop();
	}

	public Clip getClip() {
		return clip;
	}

	public void setClip(Clip clip) {
		this.clip = clip;
	}

	public URL[] getSoundURL() {
		return soundURL;
	}

	public void setSoundURL(URL[] soundURL) {
		this.soundURL = soundURL;
	}
	
	
	

}
