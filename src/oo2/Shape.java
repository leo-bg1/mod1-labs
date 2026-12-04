package oo2;

public class Shape {

    // Position and size
    public int x, y, w, h;

    // Movement direction
    private int dirX, dirY;

    // Shape type
    private ShapeType shapeType;

    // Shared world dimensions
    public static int worldX = 0;
    public static int worldY = 0;
    public static int worldW;
    public static int worldH;

    // Constructor with shape type
    public Shape(int x, int y, int w, int h,
                 int dirX, int dirY, ShapeType shapeType) {

        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
        this.dirX = dirX;
        this.dirY = dirY;
        this.shapeType = shapeType;
    }

    // Constructor with default movement and Oval shape
    public Shape(int x, int y, int w, int h) {
        this(x, y, w, h, 1, 1, ShapeType.Oval);
    }

    // Getter for shape type
    public ShapeType getShapeType() {
        return shapeType;
    }

    // Move the shape
    public void move() {
        x = x + dirX;
        y = y + dirY;

        if (x < worldX) {
            x = worldX;
            dirX = -dirX;
        }

        if (y < worldY) {
            y = worldY;
            dirY = -dirY;
        }

        if (x > worldW - w) {
            x = worldW - w;
            dirX = -dirX;
        }

        if (y > worldH - h) {
            y = worldH - h;
            dirY = -dirY;
        }
    }

    // Set the shared world dimensions
    public static void setWorld(int worldH, int worldW) {
        Shape.worldX = 0;
        Shape.worldY = 0;
        Shape.worldH = worldH;
        Shape.worldW = worldW;
    }
}