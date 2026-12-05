package javagame.tilegame.entities.staticEntities;

import java.awt.Graphics;

import javagame.tilegame.Handler;
import javagame.tilegame.gfx.Assets;
import javagame.tilegame.tiles.Tile;
 
public class Tree extends StaticEntity {

	public Tree(Handler handler, float x, float y) {
		super(handler, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
		// TODO Auto-generated constructor stub
	}

	@Override
	public void tick() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render(Graphics g) {
		g.drawImage(Assets.tree, (int) (x - handler.getGameCamera().getxOffSet()),(int) (y - handler.getGameCamera().getyOffSet()),
				width, height, null);
	}

}
