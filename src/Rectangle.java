public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double width, double height) {
        this.height = height;
        this.width = width;
    }
/*  getArea() — tính diện tích hình chữ nhật
    getPerimeter() — tính chu vi hình chữ nhật
     */

    public double getArea() {
        return width * height;
    }
    public double getPerimeter() {
        return (width + height) * 2;
    }

    public void printInfo() {
        System.out.println("Diện tích hình chữ nhật là: " + getArea());
        System.out.println("Chu vi hình chữ nhật là: " + getPerimeter());
    }
}
