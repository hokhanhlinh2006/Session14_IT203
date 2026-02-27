import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        PatientService service = new PatientService();
        int choice;

        do {
            System.out.println("\n========= QUAN LY PHONG KHAM =========");
            System.out.println("1. Them benh nhan");
            System.out.println("2. Cap nhat benh nhan");
            System.out.println("3. Xoa benh nhan");
            System.out.println("4. Hien thi danh sach");
            System.out.println("5. Them ho so kham");
            System.out.println("6. Xem ho so");
            System.out.println("7. Xoa ho so");
            System.out.println("8. Tim benh nhan");
            System.out.println("9. Sap xep benh nhan");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    service.add(new Patient(id, name, age, phone));
                    break;

                case 2:
                    System.out.print("Nhap ID can cap nhat: ");
                    service.update(sc.nextLine());
                    break;

                case 3:
                    System.out.print("Nhap ID can xoa: ");
                    service.delete(sc.nextLine());
                    break;

                case 4:
                    service.displayAll();
                    break;

                case 0:
                    System.out.println("Tam biet!");
                    break;
            }

        } while (choice != 0);
    }
}