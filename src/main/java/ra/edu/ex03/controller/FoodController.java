import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import ra.edu.ex03.model.Food;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/merchant/food")
public class FoodController {

    // Mock Database bằng List tĩnh (In-Memory)
    private static List<Food> foodList = new ArrayList<>();

    // Thư mục lưu ảnh trên server vật lý
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @PostMapping("/add")
    public String handleAddFood(
            @RequestParam("name") String name,
            @RequestParam("category") String category,
            @RequestParam("price") double price,
            @RequestParam("image") MultipartFile file,
            Model model) {

        // 1. Validation: Giá tiền phải >= 0
        if (price < 0) {
            model.addAttribute("error", "Lỗi: Giá tiền không được âm.");
            return "food-add-form"; // Trả về lại form kèm thông báo lỗi
        }

        // 2. Validation: Quên đính kèm ảnh
        if (file.isEmpty()) {
            model.addAttribute("error", "Lỗi: Vui lòng đính kèm hình ảnh món ăn.");
            return "food-add-form";
        }

        // 3. Validation: Sai định dạng file (Chỉ chấp nhận .jpg, .png, .jpeg)
        String filename = file.getOriginalFilename();
        if (filename != null) {
            String lowerName = filename.toLowerCase();
            if (!lowerName.endsWith(".jpg") && !lowerName.endsWith(".png") && !lowerName.endsWith(".jpeg")) {
                model.addAttribute("error", "Lỗi: Chỉ chấp nhận ảnh định dạng .jpg, .png, hoặc .jpeg.");
                return "food-add-form";
            }
        }

        // 4. Lưu file và đẩy vào List nếu mọi điều kiện hợp lệ
        try {
            // Tạo thư mục nếu chưa tồn tại
            File directory = new File(UPLOAD_DIR);
            if (!directory.exists()) {
                directory.mkdirs();
            }

            // Chuyển file từ request vào thư mục vật lý
            File destinationFile = new File(UPLOAD_DIR + filename);
            file.transferTo(destinationFile);

            // Thêm món ăn vào danh sách
            Food newFood = new Food(name, category, price, filename);
            foodList.add(newFood);

            // Xác nhận: In thông tin ra console theo yêu cầu
            System.out.println("----- MÓN MỚI ĐÃ ĐƯỢC THÊM -----");
            System.out.println("Tên món: " + newFood.getName());
            System.out.println("Giá: " + newFood.getPrice());
            System.out.println("Ảnh lưu tại: " + destinationFile.getAbsolutePath());
            System.out.println("=> Tổng số món ăn hiện tại trong bộ nhớ: " + foodList.size());
            System.out.println("---------------------------------");

            model.addAttribute("message", "Thêm món ăn thành công!");

        } catch (IOException e) {
            model.addAttribute("error", "Đã có lỗi xảy ra khi lưu file: " + e.getMessage());
            return "food-add-form";
        }

        // Chuyển hướng hoặc trả về trang thành công
        return "food-success";
    }
}