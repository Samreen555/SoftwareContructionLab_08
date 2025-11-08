package Task_02;

public class VolumeCalculator {
    private VolumeCalculable shape;

    public VolumeCalculator(VolumeCalculable shape) {
        if (shape == null) {
            throw new IllegalArgumentException("Shape cannot be null");
        }
        this.shape = shape;
    }

    public void displayVolume() {
        int volume = shape.calculateVolume();
        System.out.println("\n=== Volume Calculation ===");
        System.out.println("Shape: " + shape.getShapeName());
        System.out.println("Dimensions: " + shape.getDimensions());
        System.out.println("Volume: " + volume);
        System.out.println("==========================");
    }

    public void setShape(VolumeCalculable shape) {
        if (shape != null) {
            this.shape = shape;
        }
    }

    public VolumeCalculable getShape() {
        return shape;
    }
}