package javagame.tilegame.entities;

import java.awt.Graphics;
import java.util.ArrayList;

import javagame.tilegame.Handler;
import javagame.tilegame.entities.creatures.Player;

public class EntityManager {
	
	private Handler handler;
	private Player player;
	private ArrayList<Entity> entities;
	
	public EntityManager(Handler handler, Player player) {
		this.handler = handler;
		this.player = player;
		this.entities = new ArrayList<Entity>();
	}

	
	
	public void tick() {
		for (int i = 0; i < entities.size() ; i++) {
			Entity e = entities.get(i);
			e.tick();
		}
		player.tick();
	}
	
	public void render(Graphics g) {
		for (Entity e: entities) {
			e.render(g);
		}
		player.render(g);
	}
	
	public void addEntity(Entity e) {
		entities.add(e);
	}
	
	public Player getPlayer() {
		return player;
	}
	
	public void setPlayer(Player player) {
		player = player;
	}
	
}
