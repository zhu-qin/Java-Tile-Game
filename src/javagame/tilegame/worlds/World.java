package javagame.tilegame.worlds;

import java.awt.Graphics;

import javagame.tilegame.Game;
import javagame.tilegame.tiles.Tile;
import javagame.tilegame.utils.Utils;

public class World {
	
	private Game game;
	public int width, height;
	public int spawnX, spawnY;
	
	public int[][] tiles;
	
	public World(Game game, String path) {
		this.game = game;
		loadWorld(path);
	}
	
	public void tick() {
		
	}
	
	
	//review this code
	public void render(Graphics g) {
		for (int y = 0; y < height; y++) {
			for (int x = 0; x < width; x++) {
				getTile(x,y).render(g, (int)(x*Tile.TILE_WIDTH - game.getGameCamera().getxOffSet()), 
						(int)(y*Tile.TILE_HEIGHT - game.getGameCamera().getyOffSet()));
			}
		}
	}
	
	public Tile getTile(int x, int y) {
		Tile t = Tile.tiles[tiles[x][y]];
		if (t == null) {
			return Tile.tiles[1];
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
}
