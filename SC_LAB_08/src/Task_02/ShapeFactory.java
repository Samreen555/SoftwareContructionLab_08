package Task_02;

public class ShapeFactory {
    public static VolumeCalculable createBox(int length, int width, int height) {
        return new Box(length, width, height);
    }

    public static VolumeCalculable createCylinder(int radius, int height) {
        return new Cylinder(radius, height);
    }

    public static VolumeCalculable createSphere(int radius) {
        return new Sphere(radius);
    }
}