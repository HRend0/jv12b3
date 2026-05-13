import java.util.ArrayList;
import java.util.Scanner;

interface IPromotion {
    void applyDiscount(double percentage);
}

abstract class Drink implements IPromotion {
    private String id;
    private String name;
    private double price;

    public Drink(String id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public abstract void prepare();

    @Override
    public void applyDiscount(double percentage) {
        this.price = this.price * (1 - percentage / 100);
    }

    public void showInfo() {
        System.out.printf("ID: %s | Món: %-15s | Giá: %,.0f VNĐ | Pha chế: ", id, name, price);
        prepare();
    }
}

class Coffee extends Drink {
    public Coffee(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Pha bằng máy.");
    }
}

class FruitTea extends Drink {
    public FruitTea(String id, String name, double price) {
        super(id, name, price);
    }

    @Override
    public void prepare() {
        System.out.println("Lắc với đá và trái cây tươi.");
    }
}

public class b3 {
    private static ArrayList<Drink> menu = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== QUẢN LÝ MENU CÀ PHÊ =====");
            System.out.println("1. Thêm món mới");
            System.out.println("2. Hiển thị Menu");
            System.out.println("3. Áp dụng mã giảm giá toàn menu");
            System.out.println("4. Xóa món khỏi menu");
            System.out.println("5. Thống kê giá trung bình");
            System.out.println("6. Thoát");
            System.out.print("Chọn chức năng: ");

            int choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1: addDrink(); break;
                case 2: showMenu(); break;
                case 3: applyPromo(); break;
                case 4: removeDrink(); break;
                case 5: statistics(); break;
                case 6: return;
                default: System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }

    private static void addDrink() {
        System.out.print("Loại (1-Cà phê, 2-Trà trái cây): ");
        int type = Integer.parseInt(sc.nextLine());
        System.out.print("Nhập ID: "); String id = sc.nextLine();
        System.out.print("Nhập tên món: "); String name = sc.nextLine();
        System.out.print("Nhập giá: "); double price = Double.parseDouble(sc.nextLine());

        if (type == 1) menu.add(new Coffee(id, name, price));
        else menu.add(new FruitTea(id, name, price));
        System.out.println("Đã thêm thành công!");
    }

    private static void showMenu() {
        if (menu.isEmpty()) {
            System.out.println("Menu hiện đang trống!");
            return;
        }
        System.out.println("\n--- MENU ĐỒ UỐNG ---");
        for (Drink d : menu) d.showInfo();
    }

    private static void applyPromo() {
        System.out.print("Nhập % giảm giá (ví dụ 10): ");
        double pct = Double.parseDouble(sc.nextLine());
        for (Drink d : menu) {
            d.applyDiscount(pct);
        }
        System.out.println("Đã cập nhật giá mới cho toàn menu!");
    }

    private static void removeDrink() {
        System.out.print("Nhập ID món cần xóa: ");
        String id = sc.nextLine();
        boolean removed = menu.removeIf(d -> d.getId().equalsIgnoreCase(id));
        if (removed) System.out.println("Xóa thành công!");
        else System.out.println("Không tìm thấy món!");
    }

    private static void statistics() {
        if (menu.isEmpty()) {
            System.out.println("Không có dữ liệu thống kê.");
            return;
        }
        double total = 0;
        for (Drink d : menu) total += d.getPrice();
        System.out.printf("Giá trung bình của Menu: %,.0f VNĐ\n", (total / menu.size()));
    }
}