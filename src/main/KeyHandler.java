package main;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener{
	
	public boolean upPressed, leftPressed, downPressed, rightPressed, spacePressed, enterPressed, fallActivated, leftRightReleased;

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyPressed(KeyEvent e) {
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_W || code==KeyEvent.VK_UP) {
			upPressed = true;
		}
		if(code == KeyEvent.VK_A || code==KeyEvent.VK_LEFT) {
			leftPressed = true;
			leftRightReleased=false;
		}
		if(code == KeyEvent.VK_S || code==KeyEvent.VK_DOWN) {
			downPressed = true;
		}
		if(code == KeyEvent.VK_D || code==KeyEvent.VK_RIGHT) {
			rightPressed = true;
			leftRightReleased=false;
		}
		if(code == KeyEvent.VK_SPACE) {
			spacePressed = true;
		}
		if(code == KeyEvent.VK_ENTER) {
			enterPressed = true;
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
		int code = e.getKeyCode();
		
		if(code == KeyEvent.VK_W || code==KeyEvent.VK_UP) {
			upPressed = false;
		}
		if(code == KeyEvent.VK_A || code==KeyEvent.VK_LEFT) {
			leftPressed = false;
			leftRightReleased=true;
		}
		if(code == KeyEvent.VK_S || code==KeyEvent.VK_DOWN) {
			downPressed = false;
		}
		if(code == KeyEvent.VK_D || code==KeyEvent.VK_RIGHT) {
			rightPressed = false;
			leftRightReleased=true;
		}
		if(code == KeyEvent.VK_SPACE) {
			spacePressed = false;
			fallActivated = true;
		}
		if(code == KeyEvent.VK_ENTER) {
			enterPressed = false;
		}
		
	}

	public boolean isUpPressed() {
		return upPressed;
	}

	public void setUpPressed(boolean upPressed) {
		this.upPressed = upPressed;
	}

	public boolean isLeftPressed() {
		return leftPressed;
	}

	public void setLeftPressed(boolean leftPressed) {
		this.leftPressed = leftPressed;
	}

	public boolean isDownPressed() {
		return downPressed;
	}

	public void setDownPressed(boolean downPressed) {
		this.downPressed = downPressed;
	}

	public boolean isRightPressed() {
		return rightPressed;
	}

	public void setRightPressed(boolean rightPressed) {
		this.rightPressed = rightPressed;
	}

	public boolean isSpacePressed() {
		return spacePressed;
	}

	public void setSpacePressed(boolean spacePressed) {
		this.spacePressed = spacePressed;
	}

	public boolean isEnterPressed() {
		return enterPressed;
	}

	public void setEnterPressed(boolean enterPressed) {
		this.enterPressed = enterPressed;
	}

	public boolean isFallActivated() {
		return fallActivated;
	}

	public void setFallActivated(boolean fallActivated) {
		this.fallActivated = fallActivated;
	}

	public boolean isLeftRightReleased() {
		return leftRightReleased;
	}

	public void setLeftRightReleased(boolean leftRightReleased) {
		this.leftRightReleased = leftRightReleased;
	}
	
	

}