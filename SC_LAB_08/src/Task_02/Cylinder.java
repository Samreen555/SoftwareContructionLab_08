package Task_02;

public class Cylinder implements VolumeCalculable {
    private int radius;
    private int height;

    public Cylinder(int radius, int height) {
        if (radius <= 0 || height <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        this.radius = radius;
        this.height = height;
    }

    @Override
    public int calculateVolume() {
        return (int) (Math.PI * radius * radius * height);
    }

    @Override
    public String getShapeName() {
        return "Cylinder";
    }

    @Override
    public String getDimensions() {
        return String.format("Radius: %d, Height: %d", radius, height);
    }

    public int getRadius() { return radius; }
    public int getHeight() { return height; }
}