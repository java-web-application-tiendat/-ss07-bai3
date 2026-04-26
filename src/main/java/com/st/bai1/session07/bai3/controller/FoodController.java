package com.st.bai1.session07.bai3.controller;

import com.st.bai1.session07.bai3.model.Food;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class FoodController {

    private static final List<Food> foodList = new ArrayList<>();
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @PostMapping("/addFood")
    public String addFood(@RequestParam("name") String name,
                          @RequestParam("category") String category,
                          @RequestParam("price") double price,
                          @RequestParam("image") MultipartFile file) throws IOException {

        // Kiểm tra file rỗng
        if (file.isEmpty()) {
            throw new RuntimeException("Bạn phải đính kèm ảnh!");
        }

        // Kiểm tra định dạng file
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null ||
                !(originalFilename.endsWith(".jpg") || originalFilename.endsWith(".png") || originalFilename.endsWith(".jpeg"))) {
            throw new RuntimeException("Chỉ chấp nhận file ảnh (.jpg, .png, .jpeg)!");
        }

        // Kiểm tra giá tiền
        if (price < 0) {
            throw new RuntimeException("Giá tiền phải >= 0!");
        }

        // Lưu file vào thư mục
        File dest = new File(UPLOAD_DIR + originalFilename);
        file.transferTo(dest);

        // Thêm vào danh sách
        Food food = new Food(name, category, price, dest.getAbsolutePath());
        foodList.add(food);

        // In ra console
        System.out.println("Món vừa thêm: " + food);
        System.out.println("Tổng số món hiện có: " + foodList.size());

        return "success"; // trả về view success.jsp
    }
}
