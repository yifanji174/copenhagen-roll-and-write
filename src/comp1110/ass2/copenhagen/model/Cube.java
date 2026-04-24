package comp1110.ass2.copenhagen.model;

public class Cube {
    private int x;
    private int y;
    private String color;
    private boolean isOccupied;
    private boolean windows;

    /**
     * @author Jerry Yang
     */
    public Cube(int x, int y, String color, boolean isOccupied, boolean windows) {
        this.x = x;
        this.y = y;
        this.color = color;
        this.isOccupied = isOccupied;
        this.windows = windows;
    }

    /**
     * @author Jerry Yang
     */
    public int getX() {
        return x;
    }

    /**
     * @author Jerry Yang
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * @author Jerry Yang
     */
    public int getY() {
        return y;
    }

    /**
     * @author Jerry Yang
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * @author Jerry Yang
     */
    public String getColor() {
        return color;
    }

    /**
     * @author Jerry Yang
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * @author Jerry Yang
     */
    public boolean isOccupied() {
        return isOccupied;
    }

    /**
     * @author Jerry Yang
     */
    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    /**
     * @author Jerry Yang
     */
    public boolean isWindows() {
        return windows;
    }

    /**
     * @author Jerry Yang
     */
    public void setWindows(boolean windows) {
        this.windows = windows;
    }
}
