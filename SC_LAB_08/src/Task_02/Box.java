package Task_02;

public class Box implements VolumeCalculable {
    private int length;
    private int width;
    private int height;

    public Box(int length, int width, int height) {
        if (length <= 0 || width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Dimensions must be positive");
        }
        this.length = length;
        this.width = width;
        this.height = height;
    }

    @Override
    public int calculateVolume() {
        return length * width * height;
    }

    @Override
    public String getShapeName() {
        return "Box";
    }

    @Override
    public String getDimensions() {
        return String.format("Length: %d, Width: %d, Height: %d", length, width, height);
    }

    public int getLength() { return length; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
}