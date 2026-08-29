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
		soundURL[0] = getClass().getResource("/sound/Stage1.wav");
		soundURL[1] = getClass().getResource("/sound/Stage2.wav");
		soundURL[2] = getClass().getResource("/sound/Stage3.wav");
		soundURL[3] = getClass().getResource("/sound/Stage4.wav");
		soundURL[4] = getClass().getResource("/sound/Stage5.wav");
		soundURL[5] = getClass().getResource("/sound/DeathSound.wav");
		soundURL[6] = getClass().getResource("/sound/WinSound.wav");
		
		
	}
	
	public void setFile(int i) {
		
			AudioInputStream ais;
			try {
				ais = AudioSystem.getAudioInputStream(soundURL[i]);
				clip = AudioSystem.getClip();
				clip.open(ais);

			} catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		
	}
	public void play() {
		clip.start();
	}
	
	public void loop() {
		clip.loop(clip.LOOP_CONTINUOUSLY);
	}
	
	public void stop() {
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
