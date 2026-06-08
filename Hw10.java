package test;
class Volume {

    // private variables (data hiding)
    private double length;
    private double width;
    private double height;
    private double radius;

    // setters
    public void setLength(double length) {
        this.length = length;
    }

    public void setWidth(double width) {
        this.width = width;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    // Volume of Cube
    public void cubeVolume() {
        double volume = length * length * length;
        System.out.println("Volume of Cube = " + volume);
    }

    
    public void cuboidVolume() {
        double volume = length * width * height;
        System.out.println("Volume of Cuboid = " + volume);
    }

    // Volume of Cylinder
    public void cylinderVolume() {
        double volume = 3.14 * radius * radius * height;
        System.out.println("Volume of Cylinder = " + volume);
    }
}

// Main class
public class Hw10 {
    public static void main(String[] args) {

        Volume v = new Volume();

        // Cube
        v.setLength(5);
        v.cubeVolume();

        System.out.println();

        
        v.setLength(10);
        v.setWidth(5);
        v.setHeight(4);
        v.cuboidVolume();

        System.out.println();

        // Cylinder
        v.setRadius(3);
        v.setHeight(7);
        v.cylinderVolume();
    }
}