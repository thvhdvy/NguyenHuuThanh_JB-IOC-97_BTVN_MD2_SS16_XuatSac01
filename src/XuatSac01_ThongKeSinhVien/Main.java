package XuatSac01_ThongKeSinhVien;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Nguyen Van A", "CNTT", 8.5));
        students.add(new Student("Tran Thi B", "Kinh Te", 7.8));
        students.add(new Student("Le Van C", "Marketing", 6.9));
        students.add(new Student("Pham Thi D", "CNTT", 9.1));
        students.add(new Student("Hoang Van E", "Du Lich", 7.2));
        students.add(new Student("Vo Thi F", "Ngon Ngu Anh", 8.0));
        students.add(new Student("Dang Van G", "Ke Toan", 5.9));
        students.add(new Student("Bui Thi H", "CNTT", 8.7));
        students.add(new Student("Do Van I", "Quan Tri Kinh Doanh", 6.5));
        students.add(new Student("Nguyen Thi K", "Marketing", 9.4));

        System.out.println("Thong ke sinh vien theo chuyen nganh: ");
        Map<String, Long> result = students.stream().collect(
                Collectors.groupingBy(Student::getMajor, Collectors.counting())
        );
        System.out.println("Sap xep ket qua theo so luong sinh vien giam dan: ");
        result.entrySet().stream().sorted(
                Map.Entry.<String, Long>comparingByValue().reversed()
        ).forEach(System.out::println);
        System.out.println("In ket qua: ");
        result.forEach((k, v) -> System.out.println("Chuyen nganh: " + k + ": " + "So luong: " + v));
    }
}
