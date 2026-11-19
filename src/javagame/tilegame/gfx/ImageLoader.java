package javagame.tilegame.gfx;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;

public class ImageLoader {
	public static BufferedImage loadImage(String path) {
		try {
			  URL url = ImageLoader.class.getResource(path);

		        if (url == null) {
		            throw new RuntimeException(
		                "Image resource not found: " + path
		            );
		        }

		        BufferedImage image = ImageIO.read(url);

		        if (image == null) {
		            throw new RuntimeException(
		                "Unsupported or invalid image format: " + url
		            );
		        }

		        System.out.println("Image loaded: " + url);
		        System.out.println(
		            "Width: " + image.getWidth() +
		            ", Height: " + image.getHeight()
		        );

		        return image;
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			System.exit(1);
		}
		return null;
	}
}
