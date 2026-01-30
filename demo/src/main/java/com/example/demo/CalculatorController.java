package com.example.demo;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {

    // 1. Khi người dùng vào trang web -> Hiển thị Form nhập
    @GetMapping("/calculator")
    public String hienThiForm() {
        return "calculator"; // Trả về file calculator.html
    }

    // 2. Khi người dùng bấm nút "Tính toán" -> Xử lý dữ liệu
    @PostMapping("/calculator")
    public String xuLyTinhToan(
            @RequestParam("soA") double a,             // Hứng số A từ form
            @RequestParam("soB") double b,             // Hứng số B từ form
            @RequestParam("phepTinh") String phepTinh, // Hứng phép tính (+, -, *, /)
            Model model) {                             // Dùng để gửi kết quả về lại giao diện

        double ketQua = 0;
        String thongBao = "";

        // Logic tính toán
        switch (phepTinh) {
            case "+":
                ketQua = a + b;
                break;
            case "-":
                ketQua = a - b;
                break;
            case "*":
                ketQua = a * b;
                break;
            case "/":
                if (b == 0) {
                    thongBao = "Không thể chia cho 0!";
                } else {
                    ketQua = a / b;
                }
                break;
        }

        // Gửi kết quả ra màn hình
        model.addAttribute("kq", ketQua);
        model.addAttribute("msg", thongBao);

        // Gửi lại số vừa nhập để không bị mất
        model.addAttribute("soA", a);
        model.addAttribute("soB", b);

        return "calculator"; // Quay lại trang cũ để hiện kết quả
    }
}
