package javagame.tilegame.worlds;

import java.awt.Graphics;

import javagame.tilegame.Game;
import javagame.tilegame.Handler;
import javagame.tilegame.entities.EntityManager;
import javagame.tilegame.entities.creatures.Player;
import javagame.tilegame.entities.staticEntities.Tree;
import javagame.tilegame.items.ItemManager;
import javagame.tilegame.tiles.Tile;
import javagame.tilegame.utils.Utils;

public class World {
	
	private Handler handler;
	public int width, height;
	public int spawnX, spawnY;
	private EntityManager entityManager;
	private ItemManager itemManager;
	
	public int[][] tiles;
	
	public World(Handler handler, String path) {
		this.handler = handler;
		entityManager = new EntityManager(handler, new Player(handler,20,20));
		itemManager = new ItemManager(handler);
		
		
		
		entityManager.addEntity(new Tree(handler, 100, 100));
		entityManager.addEntity(new Tree(handler, 50, 200));
		entityManager.addEntity(new Tree(handler, 25, 300));
		
		loadWorld(path);
		
		entityManager.getPlayer().setX(spawnX);
		entityManager.getPlayer().setY(spawnY);
	}
	
	public EntityManager getEntityManager() {
		return entityManager;
	}

	public void tick() {
		itemManager.tick();
		entityManager.tick();
	}
	
	
	//review this code
	public void render(Graphics g) {
		int xStart = (int) Math.max(0, handler.getGameCamera().getxOffSet()/Tile.TILE_WIDTH);
		int xEnd = (int) Math.min(width, (handler.getGameCamera().getxOffSet() + handler.getWidth())/Tile.TILE_WIDTH + 1);
		int yStart = (int) Math.max(0, handler.getGameCamera().getyOffSet()/Tile.TILE_HEIGHT);
		int yEnd = (int) Math.min(height, (handler.getGameCamera().getyOffSet() + handler.getHeight())/Tile.TILE_HEIGHT + 1);
		
		
		for (int y = yStart; y < yEnd; y++) {
			for (int x = xStart; x < xEnd; x++) {
				getTile(x,y).render(g, (int)(x*Tile.TILE_WIDTH - handler.getGameCamera().getxOffSet()), 
						(int)(y*Tile.TILE_HEIGHT - handler.getGameCamera().getyOffSet()));
			}
		}
		
		//render entities
		itemManager.render(g);
		entityManager.render(g);
		
	}
	
	public Handler getHandler() {
		return handler;
	}

	public void setHandler(Handler handler) {
		this.handler = handler;
	}

	public ItemManager getItemManager() {
		return itemManager;
	}

	public void setItemManager(ItemManager itemManager) {
		this.itemManager = itemManager;
	}

	public Tile getTile(int x, int y) {
		if (x < 0 || y < 0 || x >= width || y >= height) {
			return Tile.grassTile;
		}
		
		Tile t = Tile.tiles[tiles[x][y]];
		if (t == null) {
			return Tile.grassTile;
		}
		return t;
	}
	
	public void loadWorld(String path) {
		String file = Utils.loadFileAsString(path);
		String[] tokens = file.split("\\s+");
		width = Utils.parseInt(tokens[0]);
		height = Utils.parseInt(tokens[1]);
		spawnX = Utils.parseInt(tokens[2]);
		spawnY = Utils.parseInt(tokens[3]);
		
		
		tiles = new int[width][height];
		
		for (int y = 0; y < height; y ++) {
			for (int x = 0; x < width; x ++) {
				tiles[x][y] = Utils.parseInt(tokens[(x + y* width) + 4]);
			}
		}
		
		
		
	}
	
	public int getWdith() {
		return width;
	}
	
	public int getHeight() {
		return height;
	}
}
