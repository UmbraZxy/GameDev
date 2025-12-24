package com.umbradev.graficos;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class PlayerBasicMove {
private BufferedImage basicmove;
	
	public PlayerBasicMove(String path) {
		
		try {
			basicmove = ImageIO.read(getClass().getResource(path));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public BufferedImage getSprite(int x, int y, int width, int height) {
		return basicmove.getSubimage(x, y, width, height);
	}
}

