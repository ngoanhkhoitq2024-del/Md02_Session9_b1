import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhập chiều dài: ");
        double height = Double.parseDouble(scanner.nextLine());
        System.out.print("Nhập chiều rộng: ");
        double width = Double.parseDouble(scanner.nextLine());

        Rectangle rectangle = new Rectangle(height, width);

        rectangle.printInfo();
    }
}