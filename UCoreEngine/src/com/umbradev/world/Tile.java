package com.umbradev.world;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.umbradev.main.Camera;
import com.umbradev.main.Game;

public class Tile {
	
	//Padrao
	public static BufferedImage Grama = Game.tilesheet.getSprite(16, 16, 16, 16) ;
	public static BufferedImage Grama01 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Grama02 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Grama03 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Grama04 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Grama05 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Grama06 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Grama07 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Grama08 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Flor = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	
	//Objetos
	public static BufferedImage Bau = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage Placa = Game.tilesheet.getSprite(0, 0, 16, 16) ;

	//Pedras
	
	public static BufferedImage PedraPequena = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	
	//Pedra Grande #1
	public static BufferedImage PedraG1 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage PedraG2 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage PedraG3 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	public static BufferedImage PedraG4 = Game.tilesheet.getSprite(0, 0, 16, 16) ;

	//Pedra Grande #1
		public static BufferedImage PedraGG1 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage PedraGG2 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage PedraGG3 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage PedraGG4 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
	
	//Tree ARVORE OAK
	public static BufferedImage treeOAK01 = Game.tilesheet.getSprite(256, 448, 16, 16) ;
	public static BufferedImage treeOAK02 = Game.tilesheet.getSprite(256, 464, 16, 16) ;
	public static BufferedImage treeOAK03 = Game.tilesheet.getSprite(256, 480, 16, 16) ;
	public static BufferedImage treeOAK04 = Game.tilesheet.getSprite(272, 448, 16, 16) ;
	public static BufferedImage treeOAK05 = Game.tilesheet.getSprite(272, 464, 16, 16) ;
	public static BufferedImage treeOAK06 = Game.tilesheet.getSprite(272, 480, 16, 16) ;
	public static BufferedImage treeOAK07 = Game.tilesheet.getSprite(320, 496, 16, 16) ;
	public static BufferedImage treeOAK08 = Game.tilesheet.getSprite(336, 496, 16, 16) ;
	
	//Tree ARVORE OAK
		public static BufferedImage tree01 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage tree02 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage tree03 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage tree04 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage tree05 = Game.tilesheet.getSprite(0, 0, 16, 16) ; 
		public static BufferedImage tree06 = Game.tilesheet.getSprite(0, 0, 16, 16) ;		
		public static BufferedImage tree07 = Game.tilesheet.getSprite(0, 0, 16, 16) ;		
		public static BufferedImage tree08 = Game.tilesheet.getSprite(0, 0, 16, 16) ;		
	
	//Relevo
		//RELEVO #1
		public static BufferedImage RLV01 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV02 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV03 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV04 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV05 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV06 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV07 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV08 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV09 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV10 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV11 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV12 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV13 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV14 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV15 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV16 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV17 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV18 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV19 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV20 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV21 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV22 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV23 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV24 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV25 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV26 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV27 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV28 = Game.tilesheet.getSprite(0, 0, 16, 16) ;
		public static BufferedImage RLV29 = Game.tilesheet.getSprite(0, 0, 16, 16) ;

		
	
	
	private BufferedImage sprite;
	private int x,y;
	
	public Tile(int x,int y, BufferedImage sprite){
		this.x = x;
		this.y = y;
		this.sprite = sprite;
	}
	
	public void render(Graphics g) {
		g.drawImage(sprite, x - Camera.x, y - Camera.y, null);
	}
}
