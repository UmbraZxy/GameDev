package com.umbradev.graficos;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Itens {
private BufferedImage itens;
	
	public Itens(String path) {
		
		try {
			itens = ImageIO.read(getClass().getResource(path));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	public BufferedImage getSprite(int x, int y, int width, int height) {
		return itens.getSubimage(x, y, width, height);
	}
}

