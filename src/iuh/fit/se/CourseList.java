package iuh.fit.se;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Lớp quản lý danh sách các khóa học.
 * 
 * Hỗ trợ thêm, xóa, tìm kiếm, sắp xếp khóa học.
 * 
 * Created on 04-Sep-2025.
 * 
 * @author Lê Nguyễn Đức Phú
 * @version 1.0
 * @since 2025-09-04
 */
public class CourseList {
    private List<Course> courses;

    /**
     * Khởi tạo danh sách khóa học mới.
     */
    public CourseList() {
        courses = new ArrayList<>();
    }

    /**
     * Thêm một khóa học mới vào danh sách.
     * 
     * @param course Khóa học cần thêm
     * @return true nếu thêm thành công, false nếu mã khóa học đã tồn tại
     */
    public boolean addCourse(Course course) {
        if (findCourseById(course.getId()) != null) {
            return false; // Mã khóa học đã tồn tại
        }
        courses.add(course);
        return true;
    }

    /**
     * Xóa khóa học theo mã.
     * 
     * @param id Mã khóa học cần xóa
     * @return true nếu xóa thành công, false nếu không tìm thấy
     */
    public boolean removeCourse(String id) {
        Course course = findCourseById(id);
        if (course == null) {
            return false;
        }
        courses.remove(course);
        return true;
    }

    /**
     * Tìm khóa học theo mã.
     * 
     * @param id Mã khóa học cần tìm
     * @return Khóa học nếu tìm thấy, null nếu không tìm thấy
     */
    public Course findCourseById(String id) {
        for (Course c : courses) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Tìm khóa học theo tên (tìm tương đối).
     * 
     * @param keyword Từ khóa tìm kiếm trong tên khóa học
     * @return Danh sách các khóa học phù hợp
     */
    public List<Course> findCoursesByTitle(String keyword) {
        String lower = keyword.toLowerCase();
        return courses.stream()
                .filter(c -> c.getTitle().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    /**
     * Tìm khóa học theo khoa phụ trách.
     * 
     * @param department Tên khoa phụ trách
     * @return Danh sách các khóa học thuộc khoa đó
     */
    public List<Course> findCoursesByDepartment(String department) {
        String lower = department.toLowerCase();
        return courses.stream()
                .filter(c -> c.getDepartment().toLowerCase().equals(lower))
                .collect(Collectors.toList());
    }

    /**
     * Sắp xếp danh sách khóa học theo tên (tăng dần).
     * 
     * @return Danh sách khóa học đã sắp xếp
     */
    public List<Course> sortCoursesByTitle() {
        return courses.stream()
                .sorted(Comparator.comparing(Course::getTitle))
                .collect(Collectors.toList());
    }

    /**
     * Tìm khóa học có số tín chỉ lớn nhất.
     * 
     * @return Danh sách khóa học có số tín chỉ cao nhất
     */
    public List<Course> findCoursesWithMaxCredit() {
        if (courses.isEmpty()) {
            return new ArrayList<>();
        }
        int maxCredit = courses.stream()
                .mapToInt(Course::getCredit)
                .max()
                .orElse(0);
        return courses.stream()
                .filter(c -> c.getCredit() == maxCredit)
                .collect(Collectors.toList());
    }

    /**
     * Tìm khoa phụ trách có nhiều khóa học nhất.
     * 
     * @return Tên khoa có nhiều khóa học nhất hoặc null nếu danh sách trống
     */
    public String findDepartmentWithMostCourses() {
        if (courses.isEmpty()) {
            return null;
        }
        return courses.stream()
                .collect(Collectors.groupingBy(Course::getDepartment, Collectors.counting()))
                .entrySet().stream()
                .max((e1, e2) -> e1.getValue().compareTo(e2.getValue()))
                .map(e -> e.getKey())
                .orElse(null);
    }

    /**
     * Trả về danh sách tất cả khóa học hiện có.
     * 
     * @return Danh sách tất cả khóa học
     */
    public List<Course> getAllCourses() {
        return new ArrayList<>(courses);
    }
}
