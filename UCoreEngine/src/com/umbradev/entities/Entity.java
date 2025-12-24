package com.umbradev.entities;

import java.awt.Graphics;
import java.awt.image.BufferedImage;

import com.umbradev.main.Camera;
import com.umbradev.main.Game;

public class Entity{
	
	//ITENS COLETAVEIS
	 public static BufferedImage LifePack_EN = Game.itenssheet.getSprite(0, 0, 16, 16); //e85689
	 public static BufferedImage Sword_EN = Game.itenssheet.getSprite(16, 0, 16,16); //751e6d
	 public static BufferedImage Bow_EN = Game.itenssheet.getSprite(32, 0, 16,16); //7d2e1e
	 public static BufferedImage Aljava_EN = Game.itenssheet.getSprite(48, 0, 16,16); //bd4d1e
	 public static BufferedImage Bomb_EN = Game.itenssheet.getSprite(64, 0, 16,16); //323238
	
	//TEMPORARIAMENTE
	public static BufferedImage Enemy_EN = Game.enemy.getSprite(0, 0, 16,16); //411a4a
	
	
	protected double x, y;
	protected int  width, height;
	private BufferedImage sprite;
	
	public Entity(int x,int y,int width,int height, BufferedImage sprite) {
		this.x = x;
		this.y = y;
		this.width = width;
		this.height = height;
		this.sprite = sprite;
	}
	
	public void setX(int newX) {
		this.x = newX;
	}
	
	public void setY(int newY) {
		this.y = newY;
	}
	
	public int getX() {
		return (int)this.x;
	}
	public int getY() {
		return (int)this.y;
	}
	public int getWidth() {
		return this.width;
	}
	public int getHeight() {
		return this.height;
	}
	
	public void tick() {
		
	}
	
	public void render(Graphics g) {
		g.drawImage(sprite,this.getX() - Camera.x,this.getY() - Camera.y, null);
	}
}
