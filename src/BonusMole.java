import javax.swing.ImageIcon;
import java.awt.Image;
import java.io.File;

public class BonusMole extends HoleOccupant {
    private static final int Score=1000;
    private static final int I_Size=120;
    private static ImageIcon G_MOLE;

    static {
        try {
            //FEtching Tje Image
            File imageFile = new File("gmole.png");
            if (!imageFile.exists()) {
                imageFile = new File("src/gmole.png");
            }
            if (!imageFile.exists()) {
                imageFile = new File("../gmole.png");
            }

            if (imageFile.exists()) {
                // Scaling the image
                ImageIcon originalIcon = new ImageIcon(imageFile.getAbsolutePath());
                Image scaledImage = originalIcon.getImage().getScaledInstance(
                        I_Size, I_Size, Image.SCALE_SMOOTH);
                G_MOLE = new ImageIcon(scaledImage);
                System.out.println("Bonus mole image loaded from: " + imageFile.getAbsolutePath());
            }
            else {
                System.err.println("Warning: golden_mole.png not found");
                G_MOLE = DUP("★", new java.awt.Color(255, 215, 0));
            }
        }
        catch (Exception e) {
            System.err.println("Failed to load bonus mole image: " + e.getMessage());
            G_MOLE = DUP("★", new java.awt.Color(255, 215, 0));
        }
    }

    @Override
    public int whack() {
        hide();
        return Score;
    }

    @Override
    public ImageIcon getImage(){
        return G_MOLE;
    }

    private static ImageIcon DUP(String label, java.awt.Color color) {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(I_Size, I_Size, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        java.awt.Graphics2D g2d = img.createGraphics();
        g2d.setRenderingHint(java.awt.RenderingHints.KEY_ANTIALIASING, java.awt.RenderingHints.VALUE_ANTIALIAS_ON);

        g2d.setColor(color);
        g2d.fillOval(10, 10, I_Size - 20, I_Size - 20);
        g2d.setColor(color.darker());
        g2d.setStroke(new java.awt.BasicStroke(3));
        g2d.drawOval(10, 10, I_Size - 20, I_Size - 20);

        g2d.setColor(java.awt.Color.BLACK);
        g2d.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 48));
        java.awt.FontMetrics fm = g2d.getFontMetrics();
        int x = (I_Size - fm.stringWidth(label)) / 2;
        int y = ((I_Size - fm.getHeight()) / 2) + fm.getAscent();
        g2d.drawString(label, x, y);

        g2d.dispose();
        return new ImageIcon(img);
    }
}