package com.example.lab3_data_binding.controller;

import com.example.lab3_data_binding.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class EmployeeController {

    // YÊU CẦU 2 & 3: Hiển thị 1 nhân viên duy nhất
    @GetMapping("/employee")
    public String showSingleEmployee(Model model) {
        // Khởi tạo đối tượng giả lập (Hardcode)
        Employee emp = new Employee(1, "Nguyen Van A", 1500.0);

        // Đẩy sang View
        model.addAttribute("nhanVienDon", emp);

        return "employee-detail"; // Trỏ đến file employee-detail.html
    }

    // YÊU CẦU 4 (THỬ THÁCH): Hiển thị danh sách 5 nhân viên
    @GetMapping("/employee-list")
    public String showEmployeeList(Model model) {
        // Tạo danh sách giả lập
        List<Employee> listEmp = new ArrayList<>();
        listEmp.add(new Employee(1, "Ho Thi Quynh Nhi", 2000.0));
        listEmp.add(new Employee(2, "Tran Van B", 1200.0));
        listEmp.add(new Employee(3, "Le Thi C", 3500.0));
        listEmp.add(new Employee(4, "Pham Van D", 1800.0));
        listEmp.add(new Employee(5, "Doan Thi E", 5000.0));

        // Đẩy danh sách sang View
        model.addAttribute("danhSachNhanVien", listEmp);

        return "employee-list"; // Trỏ đến file employee-list.html
    }
}
