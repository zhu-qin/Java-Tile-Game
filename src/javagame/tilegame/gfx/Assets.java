package javagame.tilegame.gfx;

import java.awt.image.BufferedImage;

public class Assets {
	
//	private static final int width = 102, height = 102;
	public static BufferedImage player, player2, player3;
	public static BufferedImage grass, dirt, tree, rock;
	public static final int playerWidth = 165, playerHeight = 240;
	
	public static BufferedImage[] player_down;
	public static BufferedImage[] player_up;
	public static BufferedImage[] player_left;
	public static BufferedImage[] player_right;
	
	public static BufferedImage[] player_up_right;
	public static BufferedImage[] player_up_left;
	public static BufferedImage[] player_down_right;
	public static BufferedImage[] player_down_left;
	
	public static BufferedImage[] c_button;
	
	
	public static void init() {
		SpriteSheet sheet = new SpriteSheet(ImageLoader.loadImage("/textures/player.png"));
		SpriteSheet sheetTiles = new SpriteSheet(ImageLoader.loadImage("/textures/tiles.png"));
		SpriteSheet buttonTiles = new SpriteSheet(ImageLoader.loadImage("/textures/test_tiles.png"));
		
		player_down = new BufferedImage[6];
		for (int x = 0; x < player_down.length; x ++) {
			player_down[x] = sheet.crop(x*playerWidth, 0, playerWidth, playerHeight);
		}
		
		player_up = new BufferedImage[6];
		for (int x = 0; x < player_up.length; x ++) {
			player_up[x] = sheet.crop(x*playerWidth, 4*playerHeight, playerWidth, playerHeight);
		}
		
		player_left = new BufferedImage[6];
		for (int x = 0; x < player_left.length; x ++) {
			player_left[x] = sheet.crop(x*playerWidth, 2*playerHeight, playerWidth, playerHeight);
		}
		
		player_right = new BufferedImage[6];
		for (int x = 0; x < player_right.length; x ++) {
			player_right[x] = sheet.crop(x*playerWidth, 6*playerHeight, playerWidth, playerHeight);
		}
		
		player_up_right = new BufferedImage[6];
		for (int x = 0; x < player_up_right.length; x ++) {
			player_up_right[x] = sheet.crop(x*playerWidth, 5*playerHeight, playerWidth, playerHeight);
		}
		
		player_up_left = new BufferedImage[6];
		for (int x = 0; x < player_up_left.length; x ++) {
			player_up_left[x] = sheet.crop(x*playerWidth, 3*playerHeight, playerWidth, playerHeight);
		}
		
		player_down_right = new BufferedImage[6];
		for (int x = 0; x < player_down_right.length; x ++) {
			player_down_right[x] = sheet.crop(x*playerWidth, 7*playerHeight, playerWidth, playerHeight);
		}
		
		player_down_left = new BufferedImage[6];
		for (int x = 0; x < player_down_left.length; x ++) {
			player_down_left[x] = sheet.crop(x*playerWidth, 1*playerHeight, playerWidth, playerHeight);
		}
		
		player = sheet.crop(0, 0, 165, 240);
		rock = sheetTiles.crop(16, 128, 16, 16);
		grass = sheetTiles.crop(16, 80, 16, 16);
		dirt = sheetTiles.crop(16, 96, 16, 16);
		
		tree = sheetTiles.crop(64, 160, 16, 16);
		
		c_button = new BufferedImage[1];
		c_button[0] = buttonTiles.crop(112, 224, 16, 16);
	}
}
