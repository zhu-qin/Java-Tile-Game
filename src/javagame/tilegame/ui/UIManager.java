package javagame.tilegame.ui;

import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

import javagame.tilegame.Handler;

public class UIManager {
	
	private Handler handler;
	private ArrayList<UIObject> objects;
	
	public UIManager(Handler handler) {
		this.setHandler(handler);
		objects = new ArrayList<UIObject>();
	}
	
	
	public void tick() {
		for (UIObject o : objects ) {
			o.tick();
		}
		
	}
	
	public void render(Graphics g) {
		for (UIObject o : objects ) {
			o.render(g);
		}
		
	}
	
	public void onMouseMove(MouseEvent e) {
		for (UIObject o : objects ) {
			o.onMouseMove(e);
		}
		
	}
	
	public void onMouseReleased(MouseEvent e) {
		for (UIObject o : objects ) {
			o.onMouseRelease(e);
		}
	}
	
	public void addObject(UIObject obj) {
		objects.add(obj);
	}
	
	public void removeObject(UIObject obj) {
		objects.remove(obj);
	}


	public Handler getHandler() {
		return handler;
	}


	public void setHandler(Handler handler) {
		this.handler = handler;
	}


	public ArrayList<UIObject> getObjects() {
		return objects;
	}


	public void setObjects(ArrayList<UIObject> objects) {
		this.objects = objects;
	}

}
