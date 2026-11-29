package javagame.tilegame;

import java.awt.Graphics;

import javagame.tilegame.entities.creatures.Player;
import javagame.tilegame.gfx.Assets;

public class GameState extends State {
	
	private Player player;
	
	public GameState(Game game) {
		super(game);
		player = new Player(game, 0,0);
	}

	@Override
	public void tick() {
		player.tick();
		
	}

	@Override
	public void render(Graphics g) {
		player.render(g);
	}

}
