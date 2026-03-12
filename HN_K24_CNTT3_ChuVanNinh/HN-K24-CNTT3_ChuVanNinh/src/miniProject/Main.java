package miniProject;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ProductTest manager = new ProductTest();

        while (true) {
            System.out.println("===== PRODUCT MANAGEMENT =====");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Cập nhật số lượng");
            System.out.println("4. Xóa sản phẩm hết hàng");
            System.out.println("5. Thoát");

            System.out.print("Chọn: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    try {
                        System.out.print("ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Name: ");
                        String name = sc.nextLine();

                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        System.out.print("Quantity: ");
                        int quantity = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Category: ");
                        String category = sc.nextLine();

                        Product p = new Product(id, name, price, quantity, category);

                        manager.addProduct(p);

                        System.out.println("Thêm thành công!");

                    } catch (InvalidProductException e) {
                        System.out.println(e.getMessage());
                    }

                    break;

                case 2:

                    break;

                case 3:

                    break;

                case 4:

                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
