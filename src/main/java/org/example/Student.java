package org.example;
public class Student {

    String studentId;
    String studentName;
    int age;

    void displayData() {
        System.out.println("Mã sinh viên: " + studentId);
        System.out.println("Tên sinh viên: " + studentName);
        System.out.println("Tuổi: " + age);
        System.out.println();
    }
}