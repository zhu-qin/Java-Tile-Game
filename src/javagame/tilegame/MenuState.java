package javagame.tilegame;

import java.awt.Color;
import java.awt.Graphics;

import javagame.tilegame.gfx.Assets;
import javagame.tilegame.ui.ClickListener;
import javagame.tilegame.ui.UIImageButton;
import javagame.tilegame.ui.UIManager;

public class MenuState extends State{
	
	private UIManager uiManager;
	
	public MenuState(Handler handler) {
		super(handler);
		uiManager = new UIManager(handler);
		handler.getMouseManager().setUIManager(uiManager);
		
		uiManager.addObject(new UIImageButton(200,200,128,64, Assets.c_button, new ClickListener() {

			@Override
			public void onClick() {
				handler.getMouseManager().setUIManager(null);
				State.setState(handler.getGame().gameState);
			}
			
		}));
	}

	@Override
	public void tick() {
		uiManager.tick();
	}

	@Override
	public void render(Graphics g) {
		uiManager.render(g);	
	}

}
