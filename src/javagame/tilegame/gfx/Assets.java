package javagame.tilegame.gfx;

import java.awt.image.BufferedImage;

public class Assets {
	
	private static final int width = 102, height = 102;
	public static BufferedImage player, player2, player3;
	
	
	public static void init() {
		SpriteSheet sheet = new SpriteSheet(ImageLoader.loadImage("/textures/knight_run.png"));
		player = sheet.crop(0, 0, width, height);
		player2 = sheet.crop(103, 0, width, height);
		player3 = sheet.crop(206, 0, width, height);
	}
}
