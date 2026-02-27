import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;

    public class DiseaseStatistics {
    public static void main(String[] args) {

        List<String> danhSach = new ArrayList<>();
        danhSach.add("Cum A");
        danhSach.add("Sot xuat huyet");
        danhSach.add("Cum A");
        danhSach.add("Covid-19");
        danhSach.add("Cum A");
        danhSach.add("Sot xuat huyet");

        TreeMap<String, Integer> thongKe = new TreeMap<>();

        for (String benh : danhSach) {

            if (thongKe.containsKey(benh)) {
                thongKe.put(benh, thongKe.get(benh) + 1);
            } else {
                thongKe.put(benh, 1);
            }
        }

        System.out.println("Bao cao thong ke (da sap xep):");

        for (String benh : thongKe.keySet()) {
            System.out.println(benh + ": " + thongKe.get(benh) + " ca");
        }
    }
}