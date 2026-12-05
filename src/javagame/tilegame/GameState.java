package javagame.tilegame;

import java.awt.Graphics;

import javagame.tilegame.entities.creatures.Player;
import javagame.tilegame.entities.staticEntities.Tree;
import javagame.tilegame.worlds.World;

public class GameState extends State {
	
	private Player player;
	private World world;
	private Tree tree;
	
	public GameState(Handler handler) {
		super(handler);
		world = new World(handler, "res/worlds/world1.txt");
		handler.setWorld(world);
//		tree = new Tree(handler, 100, 100);
		player = new Player(handler, 0,0);
	
	
	}

	@Override
	public void tick() {
//		tree.tick();
		world.tick();
//		player.tick();
	
	}

	@Override
	public void render(Graphics g) {
		world.render(g);
//		tree.render(g);
//		player.render(g);
	}

}
