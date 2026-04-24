package comp1110.ass2.copenhagen.model;

public class Tile {
    private String name;
    private int rotation;
    private boolean[] windows;

    /**
     * @author Jerry Yang
     */
    public Tile(String name,int rotation, boolean[] windows) {
        this.name = name;
        this.rotation = rotation%4;
        this.windows = windows;
    }

    /**
     * @author Jerry Yang
     */
    public String getName() {
        return name;
    }

    /**
     * @author Jerry Yang
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @author Jerry Yang
     */
    public int getRotation() {
        return rotation;
    }

    /**
     * @author Jerry Yang
     */
    public void setRotation(int rotation) {
        this.rotation = rotation;
    }

    /**
     * @author Jerry Yang
     */
    public boolean[] getWindows() {
        return windows;
    }

    /**
     * @author Jerry Yang
     */
    public void setWindows(boolean[] windows) {
        this.windows = windows;
    }
}
