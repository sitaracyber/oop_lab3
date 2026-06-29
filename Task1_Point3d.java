package Lab3_oop;

class Point3DData {
    double x, y, z;

    public Point3DData(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public void show() {
        System.out.println("Point: " + x + ", " + y + ", " + z);
    }

    public void move(double dx, double dy, double dz) {
        this.x += dx;
        this.y += dy;
        this.z += dz;
    }
}

public class Task1_Point3d {
    public static void main(String[] args) {
        Point3DData point = new Point3DData(2, 3, 4);
        point.show();

        point.move(1, 1, 1);
        point.show();
    }
}