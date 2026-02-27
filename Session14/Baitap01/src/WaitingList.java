import java.util.LinkedHashSet;
import java.util.Set;

    public class WaitingList {
    public static void main(String[] args) {

        Set<String> danhSach = new LinkedHashSet<>();

        danhSach.add("Nguyen Van A - Yen Bai");
        danhSach.add("Tran Thi B - Thai Binh");
        danhSach.add("Nguyen Van A - Yen Bai");
        danhSach.add("Le Van C - Hung Yen");
        System.out.println("Danh sach goi kham:");

        for (String ten : danhSach) {
            System.out.println(ten);
        }
    }
}