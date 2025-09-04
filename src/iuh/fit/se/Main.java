package iuh.fit.se;

import java.util.List;
import java.util.Scanner;

/**
 * Lớp điều khiển chương trình chính với menu quản lý khóa học.
 * Cung cấp các chức năng thêm, xóa, tìm kiếm, sắp xếp và hiển thị khóa học.
 * 
 * @author Lê Nguyễn Đức Phú
 * @version 1.0
 */
public class Main {

    private static CourseList courseList = new CourseList();
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Phương thức khởi tạo mặc định.
     */
    public Main() {
        // Không làm gì ở đây
    }

    /**
     * Phương thức chính khởi chạy chương trình quản lý khóa học.
     *
     * @param args Tham số dòng lệnh (không sử dụng).
     */
    public static void main(String[] args) {
        int choice;
        do {
            showMenu();
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui lòng nhập số hợp lệ.");
                choice = -1;
            }
            switch (choice) {
                case 1 -> addCourse();
                case 2 -> {
                    if (!removeCourse()) {
                        System.out.println("Không tìm thấy khóa học với mã này.");
                    } else {
                        System.out.println("Xóa khóa học thành công.");
                    }
                }
                case 3 -> findCourseById();
                case 4 -> findCoursesByTitle();
                case 5 -> findCoursesByDepartment();
                case 6 -> sortCoursesByTitle();
                case 7 -> findCoursesWithMaxCredit();
                case 8 -> findDepartmentWithMostCourses();
                case 9 -> printAllCourses();
                case 0 -> System.out.println("Thoát chương trình.");
                default -> {
                    if (choice != -1) {
                        System.out.println("Lựa chọn không hợp lệ.");
                    }
                }
            }
        } while (choice != 0);
    }

    private static void showMenu() {
        System.out.println("\n--- Quản lý khóa học ---");
        System.out.println("1. Thêm khóa học");
        System.out.println("2. Xóa khóa học");
        System.out.println("3. Tìm khóa học theo mã");
        System.out.println("4. Tìm khóa học theo tên");
        System.out.println("5. Tìm khóa học theo khoa phụ trách");
        System.out.println("6. Sắp xếp khóa học theo tên");
        System.out.println("7. Tìm khóa học có số tín chỉ lớn nhất");
        System.out.println("8. Tìm khoa phụ trách có nhiều khóa học nhất");
        System.out.println("9. Hiển thị tất cả khóa học");
        System.out.println("0. Thoát");
        System.out.print("Chọn chức năng: ");
    }

    private static void addCourse() {
        System.out.print("Nhập mã khóa học (ít nhất 3 ký tự, chữ hoặc số): ");
        String id = scanner.nextLine();
        if (!id.matches("[a-zA-Z0-9]{3,}")) {
            System.out.println("Mã khóa học không hợp lệ.");
            return;
        }

        System.out.print("Nhập tên khóa học: ");
        String title = scanner.nextLine();
        if (title.isEmpty()) {
            System.out.println("Tên khóa học không được để trống.");
            return;
        }

        System.out.print("Nhập số tín chỉ (> 0): ");
        int credit;
        try {
            credit = Integer.parseInt(scanner.nextLine());
            if (credit <= 0) {
                System.out.println("Số tín chỉ phải lớn hơn 0.");
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Số tín chỉ không hợp lệ.");
            return;
        }

        System.out.print("Nhập khoa phụ trách: ");
        String department = scanner.nextLine();

        Course course = new Course(id, title, credit, department);
        if (courseList.addCourse(course)) {
            System.out.println("Thêm khóa học thành công.");
        }
    }

    private static boolean removeCourse() {
        System.out.print("Nhập mã khóa học cần xóa: ");
        String id = scanner.nextLine();
        return courseList.removeCourse(id);
    }

    private static void findCourseById() {
        System.out.print("Nhập mã khóa học cần tìm: ");
        String id = scanner.nextLine();
        Course course = courseList.findCourseById(id);
        if (course == null) {
            System.out.println("Không tìm thấy khóa học.");
        } else {
            printCourseHeader();
            printCourse(course);
        }
    }

    private static void findCoursesByTitle() {
        System.out.print("Nhập tên khóa học cần tìm (tìm tương đối): ");
        String keyword = scanner.nextLine();
        List<Course> results = courseList.findCoursesByTitle(keyword);
        if (results == null || results.isEmpty()) {
            System.out.println("Không tìm thấy khóa học nào.");
        } else {
            printCourseHeader();
            for (Course c : results) {
                printCourse(c);
            }
        }
    }

    private static void findCoursesByDepartment() {
        System.out.print("Nhập tên khoa phụ trách cần tìm: ");
        String department = scanner.nextLine();
        List<Course> results = courseList.findCoursesByDepartment(department);
        if (results == null || results.isEmpty()) {
            System.out.println("Không tìm thấy khóa học nào.");
        } else {
            printCourseHeader();
            for (Course c : results) {
                printCourse(c);
            }
        }
    }

    private static void sortCoursesByTitle() {
        List<Course> sorted = courseList.sortCoursesByTitle();
        printCourseHeader();
        for (Course c : sorted) {
            printCourse(c);
        }
    }

    private static void findCoursesWithMaxCredit() {
        List<Course> results = courseList.findCoursesWithMaxCredit();
        if (results.isEmpty()) {
            System.out.println("Danh sách khóa học trống.");
        } else {
            System.out.println("Các khóa học có số tín chỉ lớn nhất:");
            printCourseHeader();
            for (Course c : results) {
                printCourse(c);
            }
        }
    }

    private static void findDepartmentWithMostCourses() {
        String dept = courseList.findDepartmentWithMostCourses();
        if (dept == null) {
            System.out.println("Danh sách khóa học trống.");
        } else {
            System.out.println("Khoa phụ trách có nhiều khóa học nhất: " + dept);
        }
    }

    private static void printAllCourses() {
        List<Course> allCourses = courseList.getCourses();
        if (allCourses.isEmpty()) {
            System.out.println("Danh sách khóa học trống.");
            return;
        }
        printCourseHeader();
        for (Course c : allCourses) {
            printCourse(c);
        }
    }

    private static void printCourseHeader() {
        System.out.printf("%-10s | %-30s | %-6s | %-20s%n", "Mã KH", "Tên khóa học", "Tín chỉ", "Khoa phụ trách");
        System.out.println("--------------------------------------------------------------------------------");
    }

    private static void printCourse(Course c) {
        System.out.printf("%-10s | %-30s | %-6d | %-20s%n",
                c.getId(), c.getTitle(), c.getCredit(), c.getDepartment());
    }
}
