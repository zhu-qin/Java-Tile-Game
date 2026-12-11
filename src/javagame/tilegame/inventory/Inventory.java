package javagame.tilegame.inventory;

import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

import javagame.tilegame.Handler;
import javagame.tilegame.items.Item;

public class Inventory {
	
	private Handler handler;
	private boolean active = false;
	private ArrayList<Item> inventoryItems;
	
	public Inventory(Handler handler) {
		this.handler = handler;
		inventoryItems = new ArrayList<Item>();
	}
	
	public void tick () {
		if (handler.getKeyManager().keyJustPressed(KeyEvent.VK_E)) {
			active = !active;
		}
		
		if (!active) {
			return;
		}
	}
	
	public void render(Graphics g) {
		if (!active) {
			return;
		}
	}

	public Handler getHandler() {
		return handler;
	}

	public void setHandler(Handler handler) {
		this.handler = handler;
	}
	
	public void addItem(Item itemToAdd) {
		
		for (Item i: inventoryItems) {
			if (i.getId() == itemToAdd.getId()) {
				i.setCount(i.getCount() + itemToAdd.getCount());
				System.out.println(i.getName() + " : " + i.getCount());
				return;
			}
		}
		
		inventoryItems.add(itemToAdd);
		
		
	}

}
