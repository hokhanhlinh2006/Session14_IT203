import java.util.HashMap;
import java.util.Scanner;

    public class MedicineLookup {
    public static void main(String[] args) {

        HashMap<String, String> danhMucThuoc = new HashMap<>();

        danhMucThuoc.put("T01", "Paracetamol");
        danhMucThuoc.put("T02", "Ibuprofen");
        danhMucThuoc.put("T03", "Aspirin");
        danhMucThuoc.put("T04", "Amoxicillin");
        danhMucThuoc.put("T05", "Vitamin C");

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ma thuoc: ");
        String maThuoc = sc.nextLine();

        if (danhMucThuoc.containsKey(maThuoc)) {
            System.out.println("Ten thuoc: " + danhMucThuoc.get(maThuoc));
        } else {
            System.out.println("Thuoc khong ton tai.");
        }

        sc.close();
    }
}