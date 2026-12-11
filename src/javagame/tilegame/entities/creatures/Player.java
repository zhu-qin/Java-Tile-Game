package javagame.tilegame.entities.creatures;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import javagame.tilegame.Game;
import javagame.tilegame.Handler;
import javagame.tilegame.entities.Entity;
import javagame.tilegame.gfx.Animation;
import javagame.tilegame.gfx.Assets;
import javagame.tilegame.inventory.Inventory;

public class Player extends Creature {
	
	//animations
	private Animation animateDown, animateUp, animateLeft, animateRight;
	private Animation animateUpRight, animateUpLeft, animateDownRight, animateDownLeft;
	private BufferedImage lastFrame;
	private long lastAttackTimer, attackCooldown = 500, attackTimer = lastAttackTimer;
	
	
	private Inventory inventory;
	
	public Player(Handler handler, float x, float y) {
		super(handler, x,y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);
		
		bounds.x = 8;
		bounds.y = 24;
		bounds.width = 24;
		bounds.height = 32;
		this.setWidth(44);
		
		animateDown = new Animation(100, Assets.player_down);
		animateUp = new Animation(100, Assets.player_up);
		animateLeft = new Animation(100, Assets.player_left);
		animateRight = new Animation(100, Assets.player_right);
		
		animateUpRight = new Animation(100, Assets.player_up_right);
		animateUpLeft = new Animation(100, Assets.player_up_left);
		animateDownRight = new Animation(100, Assets.player_down_right);
		animateDownLeft = new Animation(100, Assets.player_down_left);
		
		
		inventory = new Inventory(handler);
	}
	
	public void die() {
		System.out.println("Dead");
	}
	
	public void checkAttacks() {
		attackTimer += System.currentTimeMillis() - lastAttackTimer;
		lastAttackTimer = System.currentTimeMillis();
		
		if(attackTimer < attackCooldown) {
			return;
		}
		
		
		Rectangle cb = getCollisionBounds(0,0);
		
		
		
		Rectangle ar = new Rectangle();
		int arSize = 20;
		ar.width = arSize;
		ar.height = arSize;
		
		if (handler.getKeyManager().aUp) {
			ar.x = cb.x + cb.width/2 - arSize/2;
			ar.y = cb.y - arSize;
		} else if (handler.getKeyManager().aDown) {
			ar.x = cb.x + cb.width/2 - arSize/2;
			ar.y = cb.y + cb.height;
		} else if (handler.getKeyManager().aLeft) {
			ar.x = cb.x - arSize;
			ar.y = cb.y + cb.height/2 + arSize/2;
		} else if (handler.getKeyManager().aRight) {
			ar.x = cb.x + cb.width;
			ar.y = cb.y + cb.height/2 + arSize/2;
		} else {
			return;
		}
		
		
		for (Entity e: handler.getWorld().getEntityManager().getEntities()) {
			if (e.equals(this)) {
				continue;
			}
			
			if (e.getCollisionBounds(0,0).intersects(ar)) {
				e.hurt(1);
				return;
			}
		}
		
		attackTimer = 0;
	}

	@Override
	public void tick() {
		//animations
		
		animateDown.tick();
		animateUp.tick();
		animateLeft.tick();
		animateRight.tick();
		
		animateUpRight.tick();
		animateUpLeft.tick();
		
		animateDownRight.tick();
		animateDownLeft.tick();

		getInput();
		move();
		handler.getGameCamera().centerOnEntity(this);	
		checkAttacks();
		
		inventory.tick();
	}
	
	public void getInput() {
		xMove = 0;
		yMove = 0;
		if (handler.getKeyManager().up) {
			yMove = -speed;
		}
		
		if (handler.getKeyManager().down) {
			yMove = speed;
		}
		
		if (handler.getKeyManager().left) {
			xMove = -speed;
		}
		
		if (handler.getKeyManager().right) {
			xMove = speed;
		}
	}

	@Override
	public void render(Graphics g) {
		g.drawImage( getCurrentAnimationFrame(), (int)(x - handler.getGameCamera().getxOffSet()), 
				(int)(y - handler.getGameCamera().getyOffSet()), width, height, null);
		
//		g.setColor(Color.red);
//		g.fillRect((int) (x + bounds.x - handler.getGameCamera().getxOffSet()),
//				(int) (y + bounds.y - handler.getGameCamera().getyOffSet()), 
//				bounds.width, bounds.height);
		
		g.setColor(Color.red);
		g.fillRect((int) (x  - handler.getGameCamera().getxOffSet()),
				(int) (y - handler.getGameCamera().getyOffSet()), 
				3, 3);
		
		
		inventory.render(g);
	}
	
	private BufferedImage getCurrentAnimationFrame() {
		if (xMove > 0 && yMove < 0) {
			lastFrame = animateUpRight.getLastFrame();
			return animateUpRight.getCurrentFrame();
		}
		
		if (xMove < 0 && yMove < 0) {
			lastFrame = animateUpLeft.getLastFrame();
			return animateUpLeft.getCurrentFrame();
		}
		
		
		if (xMove > 0 && yMove > 0) {
			lastFrame = animateDownRight.getLastFrame();
			return animateDownRight.getCurrentFrame();
		}
		
		if (xMove < 0 && yMove > 0) {
			lastFrame = animateDownLeft.getLastFrame();
			return animateDownLeft.getCurrentFrame();
		}
		
		
		
		
		if (xMove < 0) {
			lastFrame = animateLeft.getLastFrame();
			return animateLeft.getCurrentFrame();
		}
		
		if (xMove > 0) {
			lastFrame = animateRight.getLastFrame();
			return animateRight.getCurrentFrame();
		}
		
		if (yMove < 0) {
			lastFrame = animateUp.getLastFrame();
			return animateUp.getCurrentFrame();
		}
		
		if (yMove > 0) {
			lastFrame = animateDown.getLastFrame();
			return animateDown.getCurrentFrame();
		}
		
		if (xMove == 0 && yMove == 0) {
			if (lastFrame == null) {
				return animateDown.getRestingFrame();
			} else {
				return lastFrame;
			}
		} else {
			return animateDown.getRestingFrame();
		}
		

	}
	
	public Inventory getInventory() {
		return inventory;
	}
	
	public void setInventory(Inventory inventory) {
		this.inventory = inventory;
	}

}
