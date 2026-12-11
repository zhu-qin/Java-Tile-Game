package javagame.tilegame.items;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

import javagame.tilegame.Handler;
import javagame.tilegame.gfx.Assets;

public class Item {
	
	//item handler 
	public static Item[] items = new Item[256];
	public static Item woodItem = new Item(Assets.tree, "Wood", 0);
	public static Item rockItem = new Item(Assets.rock, "Rock", 1);
	
	public static final int ITEM_WIDTH = 32, ITEM_HEIGHT = 32;
	
	protected Handler handler;
	protected BufferedImage texture;
	protected String name;
	protected int id = 0;
	protected int x,y,count; 
	protected boolean pickedUp = false;
	
	protected Rectangle bounds;
	
	public Item(BufferedImage texture, String name, int id ) {
		this.texture = texture;
		this.name = name;
		this.id = id;
		bounds = new Rectangle(x, y, ITEM_WIDTH, ITEM_HEIGHT);
		
		
		count = 1;
		items[id] = this;
	}
	
	public boolean isPickedUp() {
		return pickedUp;
	}

	public void setPickedUp(boolean pickedUp) {
		this.pickedUp = pickedUp;
	}

	public void tick() {
		if (handler.getWorld().getEntityManager().getPlayer().getCollisionBounds(0f, 0f).intersects(bounds)) {
			pickedUp = true;
			handler.getWorld().getEntityManager().getPlayer().getInventory().addItem(this);
		}		
	}
	
	public void render(Graphics g) {
		if (handler == null) {
			return;
		}
		render(g , (int) (x - handler.getGameCamera().getxOffSet()), (int) (y - handler.getGameCamera().getyOffSet()));
	}
	
	public void render(Graphics g, int x, int y) {
		g.drawImage(texture, x, y, ITEM_WIDTH, ITEM_HEIGHT, null);
	}
	
	
	public Item createItem(int x, int y) {
		Item it = new Item(texture, name, id);
		it.setPosition(x, y);
		return it;
	}
	
	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
		bounds.x = x;
		bounds.y = y;
	}
	
	public Handler getHandler() {
		return handler;
	}

	public void setHandler(Handler handler) {
		this.handler = handler;
	}

	public BufferedImage getTexture() {
		return texture;
	}

	public void setTexture(BufferedImage texture) {
		this.texture = texture;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getX() {
		return x;
	}

	public void setX(int x) {
		this.x = x;
	}

	public int getY() {
		return y;
	}

	public void setY(int y) {
		this.y = y;
	}

	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}

	public int getId() {
		return id;
	}

}
