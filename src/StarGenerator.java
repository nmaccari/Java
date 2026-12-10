import org.w3c.dom.css.RGBColor;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Random;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class StarGenerator extends JPanel {
//    private static final long serialVersionUID = 7148504528835036003L;
    boolean stop;
    int size;
    public StarGenerator(boolean blnStop, int s){
        stop=blnStop;
        size=s;
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        Random rnd=new Random();
            for (int loop=0;loop<200;loop++){
                int x,y, size;
                x=rnd.nextInt(800);
                y=rnd.nextInt(600);
                size = rnd.nextInt(5) + 1;
                g.fillOval(x,y,size,size);
            };

       if (stop){
            g.drawImage( Alien(), 350, 200, this );
        }
    }

    private BufferedImage Alien(){
         BufferedImage img = null;
        try
        {
            img = ImageIO.read( new File("images/alien.png" ));
        }
        catch ( IOException ex )
        {
            ex.printStackTrace();
        }
        return scaleImage(img,15 * size,15 *size);
    }

    public BufferedImage scaleImage(BufferedImage img, int width, int height) {
        int imgWidth = img.getWidth();
        int imgHeight = img.getHeight();
        if (imgWidth*height < imgHeight*width) {
            width = imgWidth*height/imgHeight;
        } else {
            height = imgHeight*width/imgWidth;
        }
        BufferedImage newImage = new BufferedImage(width, height,
                BufferedImage.TYPE_INT_RGB);
        Graphics2D g = newImage.createGraphics();
        try {
            g.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC);
            g.clearRect(0, 0, width, height);
            g.drawImage(img, 0, 0, width, height, null);
        } finally {
            g.dispose();
        }
        return newImage;
    }

}

