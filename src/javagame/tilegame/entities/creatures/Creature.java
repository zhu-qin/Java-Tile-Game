package javagame.tilegame.entities.creatures;

import java.awt.Graphics;

import javagame.tilegame.Game;
import javagame.tilegame.Handler;
import javagame.tilegame.entities.Entity;
import javagame.tilegame.tiles.Tile;

public abstract class Creature extends Entity {
	
	public static final int DEFAULT_HEALTH = 10;
	public static final float DEFAULT_SPEED = 3.0f;
	public static final int DEFAULT_CREATURE_WIDTH = 64,
							DEFAULT_CREATURE_HEIGHT = 64;
	
	protected int health;
	protected float speed;
	protected float xMove, yMove;
	
	public Creature(Handler handler, float x, float y, int width, int height) {
		super(handler,x,y, width, height);
		health = Creature.DEFAULT_HEALTH;
		speed = Creature.DEFAULT_SPEED;
		xMove = 0;
		yMove = 0;
	}
	
	public void move() {
		if (!checkEntityCollisions(xMove, 0f)) {
			moveX();
		}
		
		if (!checkEntityCollisions(0f, yMove) ) {
			moveY();
		}
	}
	
	public void moveX() {
		if (xMove > 0) { //moving right
			int tx = (int)(x + xMove + bounds.x + bounds.width)/Tile.TILE_WIDTH;
			if (!collisionWithTile(tx,(int) (y + bounds.y)/Tile.TILE_HEIGHT) && 
				!collisionWithTile(tx, (int) (y + bounds.y + bounds.height)/Tile.TILE_HEIGHT)	
					) {
				x += xMove;
			} else {
				x = tx*Tile.TILE_WIDTH - bounds.x - bounds.width - 1; 
			};
			
		} else if (xMove < 0) { // moving left
			int tx = (int)(x + xMove + bounds.x)/Tile.TILE_WIDTH;
			if (!collisionWithTile(tx,(int) (y + bounds.y)/Tile.TILE_HEIGHT) && 
				!collisionWithTile(tx,(int) (y + bounds.y + bounds.height)/Tile.TILE_HEIGHT)	
					) {
				x += xMove;
			} else {
				x = tx*Tile.TILE_WIDTH + Tile.TILE_WIDTH - bounds.x;
			};
		}
	}
	
	public void moveY() {
		if (yMove < 0) { //moving up
			int ty = (int)(y + yMove + bounds.y)/Tile.TILE_HEIGHT;
			if (!collisionWithTile((int)(x + bounds.x)/Tile.TILE_WIDTH, ty) && 
				!collisionWithTile((int)(x + bounds.x + bounds.width)/Tile.TILE_WIDTH, ty)
					) {
				y += yMove;
			} else {
				y = ty*Tile.TILE_HEIGHT + Tile.TILE_HEIGHT - bounds.y;
			}
			
		} else if (yMove > 0) { //moving down
			int ty = (int)(y + yMove + bounds.y + bounds.height)/Tile.TILE_HEIGHT;
			if (!collisionWithTile((int)(x + bounds.x)/Tile.TILE_WIDTH, ty) && 
				!collisionWithTile((int)(x + bounds.x + bounds.width)/Tile.TILE_WIDTH, ty)
					) {
				y += yMove;
			} else {
				y = ty*Tile.TILE_HEIGHT - bounds.y - bounds.height - 1;
			}
		}
	}
	
	protected boolean collisionWithTile(int x, int y) {
		return handler.getWorld().getTile(x, y).isSolid();
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public float getSpeed() {
		return speed;
	}

	public void setSpeed(float speed) {
		this.speed = speed;
	}

}
