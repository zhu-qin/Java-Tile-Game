package javagame.tilegame.entities.staticEntities;

import java.awt.Color;
import java.awt.Graphics;

import javagame.tilegame.Handler;
import javagame.tilegame.gfx.Assets;
import javagame.tilegame.items.Item;
import javagame.tilegame.tiles.Tile;
 
public class Tree extends StaticEntity {

	public Tree(Handler handler, float x, float y) {
		super(handler, x, y, Tile.TILE_WIDTH, Tile.TILE_HEIGHT);
		// TODO Auto-generated constructor stub
		
		bounds.x = 10;
		bounds.y = (int) (height/1.5f);
		bounds.width = width - 20;
		bounds.height = (int) (height - height/1.5f);
	}
	
	public void die() {
		System.out.println("Dead Tree");
		handler.getWorld().getItemManager().addItem(Item.rockItem.createItem((int) x, (int) y));
	}

	@Override
	public void tick() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void render(Graphics g) {
		g.drawImage(Assets.tree, (int) (x - handler.getGameCamera().getxOffSet()),(int) (y - handler.getGameCamera().getyOffSet()),
				width, height, null);
		
		
		g.setColor(Color.red);
		g.fillRect((int) (x + bounds.x - handler.getGameCamera().getxOffSet()),
				(int) (y + bounds.y - handler.getGameCamera().getyOffSet()), 
				bounds.width, bounds.height);
	}

}
