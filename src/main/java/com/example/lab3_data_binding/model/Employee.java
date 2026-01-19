package com.example.lab3_data_binding.model;

public class Employee {
    private int id;
    private String name;
    private double salary;

    // 1. Constructor không tham số (Bắt buộc phải có theo chuẩn POJO)
    public Employee() {
    }

    // 2. Constructor đầy đủ tham số (Để tạo dữ liệu cho nhanh)
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    // 3. Getter & Setter (Bắt buộc để Thymeleaf hiển thị được)
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
}