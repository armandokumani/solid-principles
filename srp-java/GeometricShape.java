// GeometricShape.java
public class GeometricShape {

    // Fields related to Geometric Computation (F=5)
    private int xUpperLeftCorner = 50;
    private int yUpperLeftCorner = 50;
    private int width = 100;
    private int height = 150;
    private Shape drawnShape; // Reference to the graphical component

    // Constructor (M=3: <init>, getXLR, getYLR)
    public GeometricShape(Shape drawnShape) {
        this.drawnShape = drawnShape;
    }

    // Method related to Computation
    public int getXLowerRightCorner() {
        return xUpperLeftCorner + width;
    }

    // Method related to Computation
    public int getYLowerRightCorner() {
        return yUpperLeftCorner + height;
    }

    // Optional utility method to trigger drawing on the linked graphical component
    public void draw() {
        if (drawnShape != null) {
            drawnShape.draw();
        }
    }
}