package pk.ammarlodhi.foodsapi.service;

import org.springframework.web.multipart.MultipartFile;
import pk.ammarlodhi.foodsapi.io.CloudinaryUploadResult;
import pk.ammarlodhi.foodsapi.io.FoodRequest;
import pk.ammarlodhi.foodsapi.io.FoodResponse;

import java.util.List;

public interface FoodService {
    CloudinaryUploadResult uploadFile(MultipartFile file);

    FoodResponse addFood(FoodRequest request, MultipartFile file);
    List<FoodResponse> readFoods();
    FoodResponse readFood(String id);
    boolean deleteFile(String filename);
    void deleteFood(String id);
}

