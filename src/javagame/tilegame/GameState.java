package javagame.tilegame;

import java.awt.Graphics;

import javagame.tilegame.entities.creatures.Player;
import javagame.tilegame.worlds.World;

public class GameState extends State {
	
	private Player player;
	private World world;
	
	public GameState(Game game) {
		super(game);
		player = new Player(game, 0,0);
		world = new World(game, "res/worlds/world1.txt");
	
	}

	@Override
	public void tick() {
		world.tick();
		player.tick();
	
	}

	@Override
	public void render(Graphics g) {
		world.render(g);
		player.render(g);
	}

}
