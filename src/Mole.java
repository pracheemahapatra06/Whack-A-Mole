import javax.swing.ImageIcon;
import java.awt.Image;
import java.io.File;

public class Mole extends HoleOccupant {
    private static final int score = 100;
    private static final int I_Size = 120; // Size for the icon
    private static ImageIcon MOLE;

    @Override
    public int whack() {
        hide();
        return score;
    }

    @Override
    public ImageIcon getImage() {
        return MOLE;
    }


    private static ImageIcon DUP(String label, java.awt.Color color) {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(
                I_Size, I_Size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g2d = img.createGraphics();
        g2d.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING,
                java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(color);
        g2d.fillOval(10, 10, I_Size - 20, I_Size - 20);
        g2d.setColor(color.darker());
        g2d.setStroke(new java.awt.BasicStroke(3));
        g2d.drawOval(10, 10, I_Size - 20, I_Size - 20);

        g2d.setColor(java.awt.Color.WHITE);
        g2d.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 36));
        java.awt.FontMetrics fm = g2d.getFontMetrics();
        int x = (I_Size - fm.stringWidth(label)) / 2;
        int y = ((I_Size - fm.getHeight()) / 2) + fm.getAscent();
        g2d.drawString(label, x, y);

        g2d.dispose();
        return new ImageIcon(img);
    }

    static {
        try {
            //Fetching the image
            File imageFile = new File("mole.png");
            if (!imageFile.exists()) {
              imageFile = new File("src/mole.png");
            }
            if (!imageFile.exists()) {
                imageFile = new File("../mole.png");
            }

            if (imageFile.exists()) {
                // scale the imge
                ImageIcon originalIcon = new ImageIcon(imageFile.getAbsolutePath());
                Image scaledImage = originalIcon.getImage().getScaledInstance(
                        I_Size, I_Size, Image.SCALE_SMOOTH);
                MOLE = new ImageIcon(scaledImage);
                System.out.println("Mole image loaded from: " + imageFile.getAbsolutePath());
            } else {
                System.err.println("Warning: mole.png not found");
                MOLE = DUP("M", java.awt.Color.ORANGE);
            }
        } catch (Exception e) {
            System.err.println("Failed to load mole image: " + e.getMessage());
            MOLE = DUP("M", java.awt.Color.ORANGE);
        }
    }


}