package com.umbradev.world;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.umbradev.entities.Aljava;
import com.umbradev.entities.Bomb;
import com.umbradev.entities.Bow;
import com.umbradev.entities.Enemy;
import com.umbradev.entities.Entity;
import com.umbradev.entities.LifePack;
import com.umbradev.entities.Sword;
import com.umbradev.main.Camera;
import com.umbradev.main.Game;

public class World {

	public static Tile[] tiles;
	public static int Width,Height;
	public static final int TILE_SIZE = 16;
	
	public World(String patch) {
		try {
			BufferedImage map = ImageIO.read(getClass().getResource(patch));
			int[] pixels = new int[map.getWidth()*map.getHeight()];
			Width = map.getWidth(); Height = map.getHeight();
			tiles = new Tile[map.getWidth()*map.getHeight()];
			map.getRGB(0,0,map.getWidth(),map.getHeight(),pixels,0,map.getWidth());
			for(int xx = 0; xx<map.getWidth();xx++) {
				for(int yy = 0; yy<map.getHeight();yy++) {
					int pixelAtual = pixels[xx + (yy*map.getWidth())];
					//Floor/chão
					tiles[xx + (yy*Width)] = new FloorTile(xx*16,yy*16,Tile.Grama);
					if(pixelAtual  == 0xFF000000) {
						//GRAMA
						tiles[xx + (yy*Width)] = new FloorTile(xx*16,yy*16,Tile.Grama);
					}else if(pixelAtual == 0xFFFFFFFF ){
						//Parede
						tiles[xx + (yy*Width)] = new WallTile(xx*16,yy*16,Tile.Barril);
						
						
						//TREE ARVORE OAK
					}else if(pixelAtual == 0xFF576a3d) {
						//#01
						tiles[xx + (yy*Width)] = new WallTile(xx*16,yy*16,Tile.treeOAK01);
					}else if(pixelAtual == 0xFF6d8343) {
						//#02
						tiles[xx + (yy*Width)] = new WallTile(xx*16,yy*16,Tile.treeOAK02);
					}else if(pixelAtual == 0xFF89a350) {
						//#04	
						tiles[xx + (yy*Width)] = new FloorTile(xx*16,yy*16,Tile.treeOAK03);
					}else if(pixelAtual == 0xFFa9bb66) {
						//#05	
						tiles[xx + (yy*Width)] = new WallTile(xx*16,yy*16,Tile.treeOAK04);
					}else if(pixelAtual == 0xFF97543c) {
						//#06	
						tiles[xx + (yy*Width)] = new WallTile(xx*16,yy*16,Tile.treeOAK05);
					}else if(pixelAtual == 0xFFbb724b) {
						//#07	
						tiles[xx + (yy*Width)] = new FloorTile(xx*16,yy*16,Tile.treeOAK06);
					}else if(pixelAtual == 0xFF85be8c) {
						//#08	
						tiles[xx + (yy*Width)] = new WallTile(xx*16,yy*16,Tile.treeOAK07);
					}else if(pixelAtual == 0xFFafd3a1) {
						//#09	
						tiles[xx + (yy*Width)] = new WallTile(xx*16,yy*16,Tile.treeOAK08);
						
						
						
						
						
						

					//ITENS COLETAVEIS
					}else if(pixelAtual == 0xFFe85689){
						//#ITEM = VIDA
						Game.entities.add(new LifePack(xx*16,yy*16,16,16,Entity.LifePack_EN));
					
					}else if(pixelAtual == 0xFF751e6d){
						//#ITEM =  ESPADA / SWORD
						Game.entities.add(new Sword(xx*16,yy*16,16,16,Entity.Sword_EN));
					
					}else if(pixelAtual == 0xFFbd4b1e){
						//#ITEM = ALJAVA
						Game.entities.add(new Aljava(xx*16,yy*16,16,16,Entity.Aljava_EN));
					
					}else if(pixelAtual == 0xFF323238){
						//#ITEM = BOMBA / BOMB
						Game.entities.add(new Bomb(xx*16,yy*16,16,16,Entity.Bomb_EN));
						
					}else if(pixelAtual == 0xFF7d2e1e){
						//#ITEM = ARCO / BOW
						Game.entities.add(new Bow(xx*16,yy*16,16,16,Entity.Bow_EN));
						
						
						
					//ENTITY ENTIDADES	
					}else if(pixelAtual == 0xFF6cbd2a) {
						//Player
						Game.player.setX(xx*16);
						Game.player.setY(yy*16);
						
					}else if(pixelAtual == 0xFF411a4a) {
						//Enemy
						Game.entities.add(new Enemy(xx*16,yy*16,16,16,Entity.Enemy_EN));
						
					}
					
					
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public static boolean isFree(int xnext,int ynext) {
		int x1 = xnext / TILE_SIZE;
		int y1 = ynext / TILE_SIZE;
		
		int x2 = (xnext + TILE_SIZE -1)/ TILE_SIZE;
		int y2 = ynext / TILE_SIZE;
		
		int x3 = xnext / TILE_SIZE;
		int y3 = (ynext + TILE_SIZE -1)/ TILE_SIZE;
		
		int x4 = (xnext + TILE_SIZE -1)/ TILE_SIZE;
		int y4 = (ynext + TILE_SIZE -1)/ TILE_SIZE;
			
		return !(tiles[x1+ (y1*World.Width)] instanceof WallTile || 
				tiles[x2+ (y2*World.Width)] instanceof WallTile ||
				tiles[x3+ (y3*World.Width)] instanceof WallTile ||
				tiles[x4+ (y4*World.Width)] instanceof WallTile);
	}
	
	
	public void render(Graphics G) {
		int xstart = Camera.x >> 4;
		int ystart = Camera.y >> 4;
		
		int xfinal = xstart + (Game.WIDTH >> 4);
		int yfinal = ystart + (Game.HEIGHT >> 4);
		
		for(int xx = xstart; xx <= xfinal; xx++) {
			for(int yy = ystart; yy <= yfinal;yy++) {
				if(xx < 0 || yy < 0 || xx >= Width || yy >= Height)
					continue;
				Tile tile = tiles[xx + (yy*Width)];
				tile.render(G);
			}
		}
	}
}
