package Task_02;

public class Sphere implements VolumeCalculable {
    private int radius;

    public Sphere(int radius) {
        if (radius <= 0) {
            throw new IllegalArgumentException("Radius must be positive");
        }
        this.radius = radius;
    }

    @Override
    public int calculateVolume() {
        return (int) ((4.0/3.0) * Math.PI * radius * radius * radius);
    }

    @Override
    public String getShapeName() {
        return "Sphere";
    }

    @Override
    public String getDimensions() {
        return String.format("Radius: %d", radius);
    }

    public int getRadius() { return radius; }
}