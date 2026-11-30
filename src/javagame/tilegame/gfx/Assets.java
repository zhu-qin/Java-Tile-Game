package javagame.tilegame.gfx;

import java.awt.image.BufferedImage;

public class Assets {
	
	private static final int width = 102, height = 102;
	public static BufferedImage player, player2, player3;
	public static BufferedImage grass, dirt, tree, rock;
	
	
	public static void init() {
		SpriteSheet sheet = new SpriteSheet(ImageLoader.loadImage("/textures/knight_run.png"));
		SpriteSheet sheetTiles = new SpriteSheet(ImageLoader.loadImage("/textures/tiles.png"));
		
		
		
		
		player = sheet.crop(0, 0, width, height);
		rock = sheetTiles.crop(16, 144, 16, 16);
		grass = sheetTiles.crop(16, 80, 16, 16);
		dirt = sheetTiles.crop(16, 96, 16, 16);
	}
}
