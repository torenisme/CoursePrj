package iuh.fit.se;

/**
 * Lớp Course đại diện cho một khóa học.
 * 
 * Bao gồm các thông tin: mã khóa học, tên khóa học, số tín chỉ và khoa phụ trách.
 * 
 * Created on 04-Sep-2025.
 * 
 * @author Lê Nguyễn Đức Phú
 * @version 1.0
 * @since 2025-09-04
 */
public class Course {
    private String id;
    private String title;
    private int credit;
    private String department;

    /**
     * Khởi tạo một đối tượng Course mới với đầy đủ thông tin.
     * 
     * @param id Mã khóa học
     * @param title Tên khóa học
     * @param credit Số tín chỉ
     * @param department Khoa phụ trách
     */
    public Course(String id, String title, int credit, String department) {
        this.id = id;
        this.title = title;
        this.credit = credit;
        this.department = department;
    }

    /**
     * Trả về mã khóa học.
     * 
     * @return Mã khóa học
     */
    public String getId() {
        return id;
    }

    /**
     * Cập nhật mã khóa học.
     * 
     * @param id Mã khóa học mới
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Trả về tên khóa học.
     * 
     * @return Tên khóa học
     */
    public String getTitle() {
        return title;
    }

    /**
     * Cập nhật tên khóa học.
     * 
     * @param title Tên khóa học mới
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Trả về số tín chỉ của khóa học.
     * 
     * @return Số tín chỉ
     */
    public int getCredit() {
        return credit;
    }

    /**
     * Cập nhật số tín chỉ của khóa học.
     * 
     * @param credit Số tín chỉ mới
     */
    public void setCredit(int credit) {
        this.credit = credit;
    }

    /**
     * Trả về khoa phụ trách khóa học.
     * 
     * @return Khoa phụ trách
     */
    public String getDepartment() {
        return department;
    }

    /**
     * Cập nhật khoa phụ trách khóa học.
     * 
     * @param department Khoa phụ trách mới
     */
    public void setDepartment(String department) {
        this.department = department;
    }

    /**
     * Trả về chuỗi mô tả đầy đủ thông tin khóa học.
     * 
     * @return Chuỗi mô tả khóa học
     */
    @Override
    public String toString() {
        return String.format("%-10s %-30s %-6d %-20s", id, title, credit, department);
    }
}
