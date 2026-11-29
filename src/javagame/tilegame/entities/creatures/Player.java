package javagame.tilegame.entities.creatures;

import java.awt.Graphics;

import javagame.tilegame.Game;
import javagame.tilegame.gfx.Assets;

public class Player extends Creature {
	
	private Game game;
	
	public Player(Game game, float x, float y) {
		super(x,y, Creature.DEFAULT_CREATURE_WIDTH, Creature.DEFAULT_CREATURE_HEIGHT);
		this.game = game;
	}

	@Override
	public void tick() {
		getInput();
		move();
		
//		if (game.getKeyManager().up) {
//			y -= 3;
//		}
//		
//		if (game.getKeyManager().down) {
//			y += 3;
//		}
//		
//		if (game.getKeyManager().left) {
//			x -= 3;
//		}
//		
//		if (game.getKeyManager().right) {
//			x += 3;
//		}
		// TODO Auto-generated method stub
		
	}
	
	public void getInput() {
		xMove = 0;
		yMove = 0;
		if (game.getKeyManager().up) {
			yMove = -speed;
		}
		
		if (game.getKeyManager().down) {
			yMove = speed;
		}
		
		if (game.getKeyManager().left) {
			xMove = -speed;
		}
		
		if (game.getKeyManager().right) {
			xMove = speed;
		}
	}

	@Override
	public void render(Graphics g) {
		g.drawImage(Assets.player, (int)x , (int) y, width, height, null);
	}

}
