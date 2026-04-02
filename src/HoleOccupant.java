import javax.swing.ImageIcon;

public abstract class HoleOccupant {
    protected boolean visible;
    protected int tR;

    public HoleOccupant() {
        this.visible = false;
        this.tR = 0;
    }


    public abstract int whack();
    public abstract ImageIcon getImage();

    public void show(int tR) {
        this.visible = true;
        this.tR = tR;
    }

    public void hide() {
        this.visible = false;
        this.tR = 0;
    }

    public void tick() {
        if (tR > 0) {
            tR--;
            if (tR == 0) {
                hide();
            }
        }
    }

    public boolean isVisible() {
        return visible;
    }

    public int getTimeRemaining() {
        return tR;
    }
}