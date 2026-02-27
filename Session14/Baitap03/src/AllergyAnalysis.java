import java.util.HashSet;
import java.util.Set;

    public class AllergyAnalysis {
        public static void main(String[] args) {

        Set<String> thuoc = new HashSet<>();
        thuoc.add("Aspirin");
        thuoc.add("Caffeine");
        thuoc.add("Paracetamol");

        Set<String> diUng = new HashSet<>();
        diUng.add("Penicillin");
        diUng.add("Aspirin");

        System.out.println("Thuoc: " + thuoc);
        System.out.println("Di ung: " + diUng);

        Set<String> canhBao = new HashSet<>(thuoc);
        canhBao.retainAll(diUng);

        System.out.println("Canh bao di ung: " + canhBao);

        Set<String> thanhPhanAnToan = new HashSet<>(thuoc);
        thanhPhanAnToan.removeAll(diUng);

        System.out.println("Thanh phan an toan: " + thanhPhanAnToan);
    }
}