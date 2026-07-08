package org.example;

public class Main {

    public static void main(String[] args) {

        // Khởi tạo đối tượng thứ nhất
        Student student1 = new Student();
        student1.studentId = "SV001";
        student1.studentName = "Nguyễn Văn A";
        student1.age = 20;

        // Khởi tạo đối tượng thứ hai
        Student student2 = new Student();
        student2.studentId = "SV002";
        student2.studentName = "Trần Thị B";
        student2.age = 21;

        // Hiển thị thông tin
        student1.displayData();
        student2.displayData();
    }
}