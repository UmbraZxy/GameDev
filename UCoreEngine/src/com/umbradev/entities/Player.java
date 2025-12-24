package com.umbradev.entities;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;

import com.umbradev.main.Camera;
import com.umbradev.main.Game;
import com.umbradev.world.World;

public class Player extends Entity {

    // INPUT
    public boolean right, left, up, down;

    // SPEED
    private double walkSpeed = 1.2;
    private double runSpeed  = 1.6;
    private double spd = walkSpeed;

    // DIREÇÕES
    public static final int DIR_DOWN  = 0;
    public static final int DIR_RIGHT = 1;
    public static final int DIR_UP    = 2;
    public static final int DIR_LEFT  = 3;

    private int dir = DIR_DOWN;

    // CONTROLE DE ANIMAÇÃO
    private int frames = 0;
    private int walkFrames = 10;
    private int runFrames  = 6;

    private int idleIndex = 0;
    private int idleMaxIndex = 3;

    private int walkIndex = 0;
    private int walkMaxIndex = 7;

    private int runIndex = 0;
    private int runMaxIndex = 7;

    private boolean moved = false;
    private boolean running = false;

    // SPRITES
    private BufferedImage[] walkDown, walkRight, walkUp;
    private BufferedImage[] runDown, runRight, runUp;
    private BufferedImage[] idleDownAnim, idleRightAnim, idleUpAnim, idleLeftAnim;

    public Player(int x, int y, int width, int height, BufferedImage sprite) {
        super(x, y, width, height, sprite);

        /* ======================
         * WALK
         * ====================== */
        walkDown  = new BufferedImage[8];
        walkRight = new BufferedImage[8];
        walkUp    = new BufferedImage[8];
        int startX = 96;
        int walkRightY = 64;
        int walkDownY  = 80;
        int walkUpY    = 96;

        for (int i = 0; i < 8; i++) {
            walkRight[i] = Game.playersheet.getSprite(startX + i * 16, walkRightY, 16, 16);
            walkDown[i]  = Game.playersheet.getSprite(startX + i * 16, walkDownY, 16, 16);
            walkUp[i]    = Game.playersheet.getSprite(startX + i * 16, walkUpY, 16, 16);
        }

        /* ======================
         * RUN
         * ====================== */
        runDown  = new BufferedImage[8];
        runRight = new BufferedImage[8];
        runUp    = new BufferedImage[8];

        int runRightY = 0;
        int runDownY  = 16;
        int runUpY    = 32;

        for (int i = 0; i < 8; i++) {
            runRight[i] = Game.playersheet.getSprite(startX + i * 16, runRightY, 16, 16);
            runDown[i]  = Game.playersheet.getSprite(startX + i * 16, runDownY, 16, 16);
            runUp[i]    = Game.playersheet.getSprite(startX + i * 16, runUpY, 16, 16);
        }

        /* ======================
         * IDLE
         * ====================== */
        idleDownAnim  = new BufferedImage[4];
        idleRightAnim = new BufferedImage[4];
        idleUpAnim    = new BufferedImage[4];
        idleLeftAnim  = new BufferedImage[4];

        for (int i = 0; i < 4; i++) {
            idleDownAnim[i]  = Game.playersheet.getSprite(i * 16, 16, 16, 16);
            idleRightAnim[i] = Game.playersheet.getSprite(i * 16, 0, 16, 16);
            idleLeftAnim[i]  = idleRightAnim[i]; // espelhado
            idleUpAnim[i]    = Game.playersheet.getSprite(i * 16, 32, 16, 16);
        }
    }

    public void tick() {
        moved = false;

        boolean isMoving = right || left || up || down;
        running = Game.shiftPressed && isMoving;

        spd = running ? runSpeed : walkSpeed;

        // MOVIMENTO
        if (right && World.isFree((int)(x + spd), getY())) {
            moved = true;
            dir = DIR_RIGHT;
            x += spd;
        } else if (left && World.isFree((int)(x - spd), getY())) {
            moved = true;
            dir = DIR_LEFT;
            x -= spd;
        }

        if (up && World.isFree(getX(), (int)(y - spd))) {
            moved = true;
            dir = DIR_UP;
            y -= spd;
        } else if (down && World.isFree(getX(), (int)(y + spd))) {
            moved = true;
            dir = DIR_DOWN;
            y += spd;
        }

        // ANIMAÇÃO
        frames++;
        int maxFrames = running ? runFrames : walkFrames;

        if (frames >= maxFrames) {
            frames = 0;

            if (moved) {
                if (running) {
                    runIndex++;
                    if (runIndex > runMaxIndex) runIndex = 0;
                } else {
                    walkIndex++;
                    if (walkIndex > walkMaxIndex) walkIndex = 0;
                }
            } else {
                idleIndex++;
                if (idleIndex > idleMaxIndex) idleIndex = 0;
            }
        }

        Camera.x = Camera.clamp(
            getX() - (Game.WIDTH / 2),
            0,
            World.Width * 16 - Game.WIDTH
        );

        Camera.y = Camera.clamp(
            getY() - (Game.HEIGHT / 2),
            0,
            World.Height * 16 - Game.HEIGHT
        );
    }

    public void render(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        BufferedImage img = null;

        if (!moved) {
            if (dir == DIR_DOWN)  img = idleDownAnim[idleIndex];
            if (dir == DIR_RIGHT) img = idleRightAnim[idleIndex];
            if (dir == DIR_UP)    img = idleUpAnim[idleIndex];
            if (dir == DIR_LEFT)  img = idleLeftAnim[idleIndex];
        } else {
            if (running) {
                if (dir == DIR_DOWN)  img = runDown[runIndex];
                if (dir == DIR_RIGHT) img = runRight[runIndex];
                if (dir == DIR_UP)    img = runUp[runIndex];
                if (dir == DIR_LEFT)  img = runRight[runIndex];
            } else {
                if (dir == DIR_DOWN)  img = walkDown[walkIndex];
                if (dir == DIR_RIGHT) img = walkRight[walkIndex];
                if (dir == DIR_UP)    img = walkUp[walkIndex];
                if (dir == DIR_LEFT)  img = walkRight[walkIndex];
            }
        }

        // ESPELHAR LEFT
        if (dir == DIR_LEFT) {
            g2.drawImage(
                img,
                getX() - Camera.x + 16,
                getY() - Camera.y,
                -16,
                16,
                null
            );
            return;
        }

        g2.drawImage(img, getX() - Camera.x, getY() - Camera.y, null);
    }
}
