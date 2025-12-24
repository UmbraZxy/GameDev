package com.umbradev.maps;

import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class mapTeste {
		private BufferedImage mapTeste;
		
		public mapTeste(String path) {
			
			try {
				mapTeste = ImageIO.read(getClass().getResource(path));
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		
		public BufferedImage getSprite(int x, int y, int width, int height) {
			return mapTeste.getSubimage(x, y, width, height);
		}
}


