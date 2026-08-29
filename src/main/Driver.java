package main;

import java.util.ArrayList;

import javax.swing.JFrame;

public class Driver {

	public static void main(String[] args) {
		//basic setup - making the game window
		System.out.println();
		JFrame game = new JFrame();
		game.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		game.setResizable(false); //not resizable
		
		GamePanel gPanel = new GamePanel(0);
		game.add(gPanel);
		game.pack();
		gPanel.startGameThread();


		
		
		
		
		
		game.setVisible(true);
		
		

	}

}


