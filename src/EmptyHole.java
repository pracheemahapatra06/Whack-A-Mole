import javax.swing.ImageIcon;

public class EmptyHole extends HoleOccupant {
    private static ImageIcon emptyImage;

    static {
        emptyImage = createEmptyIcon();
    }

    @Override
    public int whack() {
        return 0;
    }

    @Override
    public ImageIcon getImage() {
        return emptyImage;
    }

    private static ImageIcon createEmptyIcon() {
        java.awt.image.BufferedImage img = new java.awt.image.BufferedImage(
                100, 100, java.awt.image.BufferedImage.TYPE_INT_ARGB);
        return new ImageIcon(img);
    }
}