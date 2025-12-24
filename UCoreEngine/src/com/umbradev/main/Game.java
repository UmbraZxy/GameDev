package com.umbradev.main;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JFrame;

import com.umbradev.entities.Entity;
import com.umbradev.entities.Player;

import com.umbradev.graficos.Enemysheet;
import com.umbradev.graficos.Itens;
import com.umbradev.graficos.PlayerBasicMove;
import com.umbradev.graficos.Tileset;
import com.umbradev.world.World;

public class Game extends Canvas implements Runnable,KeyListener{

	private static final long serialVersionUID = 1L;
	public static JFrame frames;
	private Thread thread;
	private boolean isRunning = true;
	public static final int WIDTH = 240,HEIGHT = 160;
	private final int SCALE = 5;
	
	private BufferedImage image;
	public static Player player;
	public static boolean shiftPressed = false;

	public static List<Entity> entities;	
	public static Tileset tilesheet;
	public static Itens itenssheet;
	public static PlayerBasicMove playersheet;
	public static Enemysheet enemy;
	public static World world;
	
	public Game() {
		addKeyListener(this);
		setPreferredSize(new Dimension(WIDTH*SCALE,HEIGHT*SCALE));
		initFrame();
		//INICIALIZANDO OBJETOS
		image = new BufferedImage(WIDTH,HEIGHT,BufferedImage.TYPE_INT_RGB);
		entities = new ArrayList<Entity>();
		
		//INICIALIZANDO ARQUIVOS DE IMAGEM
		tilesheet = new Tileset("/Tileset.png");
		itenssheet = new Itens("/Itens.png");
		playersheet = new PlayerBasicMove("/BasicMoves.png");
		enemy = new Enemysheet("/Enemy01.png");
		player = new Player(0,0,16,16,playersheet.getSprite(0, 0, 16, 16));
		entities.add(player);
		world = new World("/mapTeste.png");
		
		
	}
	
	public void initFrame() {
		frames= new JFrame("U-Core Engine alpha 0.0.7 # Novos Sprites");
		frames.add(this);
		frames.setResizable(false);
		frames.pack();
		frames.setLocationRelativeTo(null);
		frames.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frames.setVisible(true);
	}
	
	public synchronized void start() {
		thread = new Thread(this);
		isRunning = true;
		thread.start();
	}
	
	public synchronized void stop() {
		isRunning = false;
		try {
			thread.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
	
	public static void main(String [] args) {
		Game game = new Game();
		game.start();
	}
	
	public void tick() {
		for(int i = 0; i < entities.size();i++) {
			Entity e = entities.get(i);
			e.tick();
		}
	}
	
	public void render() {
		BufferStrategy bs = this.getBufferStrategy();
		if(bs == null) {
			this.createBufferStrategy(3);
			return;
		}
		Graphics g = image.getGraphics();
		g.setColor(new Color(0,0,0));
		g.fillRect(0, 0, WIDTH,HEIGHT);
		/*Renderização do jogo*/
		world.render(g);
		for(int i = 0; i < entities.size();i++) {
			Entity e = entities.get(i);
			e.render(g);
		}
		g.dispose();
		g = bs.getDrawGraphics();
		g.drawImage(image,0,0,WIDTH*SCALE,HEIGHT*SCALE,null);
		bs.show();
	}
		
	public void run() {
		long lastTime = System.nanoTime();
		double amontOfTicks = 60.0;
		double ns = 1000000000 / amontOfTicks;
		double delta = 0;
		int frames = 0;
		double timer = System.currentTimeMillis();
		requestFocus();
		while(isRunning) {
			long now = System.nanoTime();
			delta+= (now - lastTime) / ns;
			lastTime = now;
			if(delta >= 1) {
				tick();
				render();
				frames++;
				delta--;
			}
			
			if(System.currentTimeMillis() - timer >= 1000) {
				System.out.println("FPS: "+ frames);
				frames = 0;
				timer+= 1000;
			}
			
		}
		
		stop();
		}

	 @Override
	// EVENTOS DE TECLADO
	 public void keyPressed(KeyEvent e) {

	     // MOVIMENTO DIREITA
	     if (e.getKeyCode() == KeyEvent.VK_RIGHT || 
	         e.getKeyCode() == KeyEvent.VK_D) {
	         player.right = true;
	     }
	     // MOVIMENTO ESQUERDA
	     else if (e.getKeyCode() == KeyEvent.VK_LEFT || 
	              e.getKeyCode() == KeyEvent.VK_A) {
	         player.left = true;
	     }

	     // MOVIMENTO CIMA
	     if (e.getKeyCode() == KeyEvent.VK_UP || 
	         e.getKeyCode() == KeyEvent.VK_W) {
	         player.up = true;
	     }
	     // MOVIMENTO BAIXO
	     else if (e.getKeyCode() == KeyEvent.VK_DOWN || 
	              e.getKeyCode() == KeyEvent.VK_S) {
	         player.down = true;
	     }

	     // SHIFT = CORRER
	     if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
	         Game.shiftPressed = true;
	     }
	 }

	 public void keyReleased(KeyEvent e) {

	     // MOVIMENTO DIREITA
	     if (e.getKeyCode() == KeyEvent.VK_RIGHT || 
	         e.getKeyCode() == KeyEvent.VK_D) {
	         player.right = false;
	     }
	     // MOVIMENTO ESQUERDA
	     else if (e.getKeyCode() == KeyEvent.VK_LEFT || 
	              e.getKeyCode() == KeyEvent.VK_A) {
	         player.left = false;
	     }

	     // MOVIMENTO CIMA
	     if (e.getKeyCode() == KeyEvent.VK_UP || 
	         e.getKeyCode() == KeyEvent.VK_W) {
	         player.up = false;
	     }
	     // MOVIMENTO BAIXO
	     else if (e.getKeyCode() == KeyEvent.VK_DOWN || 
	              e.getKeyCode() == KeyEvent.VK_S) {
	         player.down = false;
	     }

	     // SHIFT SOLTO = PARAR DE CORRER
	     if (e.getKeyCode() == KeyEvent.VK_SHIFT) {
	         Game.shiftPressed = false;
	     }
	 }

	 public void keyTyped(KeyEvent e) {
	 }


}

