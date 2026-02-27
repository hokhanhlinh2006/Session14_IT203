import java.util.*;

public class PatientService implements Manageable<Patient> {

    private Set<Patient> patients = new HashSet<>();
    private Map<String, List<MedicalRecord>> recordMap = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void add(Patient p) {
        if (patients.add(p)) {
            System.out.println("Added successfully!");
        } else {
            System.out.println("ID already exists!");
        }
    }

    @Override
    public void update(String id) {
        for (Patient p : patients) {
            if (p.getId().equals(id)) {
                System.out.print("New name: ");
                p.setName(sc.nextLine());
                System.out.print("New age: ");
                p.setAge(Integer.parseInt(sc.nextLine()));
                System.out.println("Updated!");
                return;
            }
        }
        System.out.println("Patient not found!");
    }

    @Override
    public void delete(String id) {
        patients.removeIf(p -> p.getId().equals(id));
        recordMap.remove(id);
        System.out.println("Deleted!");
    }

    @Override
    public void displayAll() {
        for (Patient p : patients) {
            p.displayInfo();
        }
    }

    public void addRecord(String patientId, MedicalRecord record) {
        recordMap.putIfAbsent(patientId, new ArrayList<>());
        recordMap.get(patientId).add(record);
    }

    public void viewRecords(String patientId) {
        List<MedicalRecord> list = recordMap.get(patientId);
        if (list == null) {
            System.out.println("No records found.");
        } else {
            list.forEach(System.out::println);
        }
    }

    public void deleteRecord(String patientId, String recordId) {
        List<MedicalRecord> list = recordMap.get(patientId);
        if (list != null) {
            list.removeIf(r -> r.getRecordId().equals(recordId));
        }
    }
    public void searchById(String id) {
        patients.stream()
                .filter(p -> p.getId().equals(id))
                .forEach(Patient::displayInfo);
    }

    public void searchByName(String name) {
        patients.stream()
                .filter(p -> p.getName().toLowerCase().contains(name.toLowerCase()))
                .forEach(Patient::displayInfo);
    }

    public void sortByAge() {
        List<Patient> list = new ArrayList<>(patients);
        list.sort((a, b) -> Integer.compare(a.getAge(), b.getAge()));
        list.forEach(Patient::displayInfo);
    }

    public void sortById() {
        List<Patient> list = new ArrayList<>(patients);
        list.sort(Comparator.comparing(Patient::getId));
        list.forEach(Patient::displayInfo);
    }
}