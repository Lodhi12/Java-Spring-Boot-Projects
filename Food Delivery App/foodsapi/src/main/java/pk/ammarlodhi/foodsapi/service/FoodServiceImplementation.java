package pk.ammarlodhi.foodsapi.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import pk.ammarlodhi.foodsapi.entity.FoodEntity;
import pk.ammarlodhi.foodsapi.io.CloudinaryUploadResult;
import pk.ammarlodhi.foodsapi.io.FoodRequest;
import pk.ammarlodhi.foodsapi.io.FoodResponse;
import pk.ammarlodhi.foodsapi.repository.FoodRepository;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class FoodServiceImplementation implements FoodService {

    private final Cloudinary cloudinary;
    private final FoodRepository foodRepository;

    public FoodServiceImplementation(Cloudinary cloudinary, FoodRepository foodRepository) {
        this.cloudinary = cloudinary;
        this.foodRepository = foodRepository;
    }
    @Override
    public CloudinaryUploadResult uploadFile(MultipartFile file) {
        try {
            Map uploadResult = cloudinary.uploader()
                    .upload(file.getBytes(), ObjectUtils.emptyMap());

            return new CloudinaryUploadResult(
                    uploadResult.get("secure_url").toString(),
                    uploadResult.get("public_id").toString()
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to upload file", e);
        }
    }

    @Override
    public FoodResponse addFood(FoodRequest request, MultipartFile file){
        FoodEntity newFoodEntity = convertToEntity(request);
        CloudinaryUploadResult uploadResult = uploadFile(file);
        newFoodEntity.setImageUrl(uploadResult.getUrl());
        newFoodEntity.setImagePublicId(uploadResult.getPublicId());
        newFoodEntity = foodRepository.save(newFoodEntity);
        return convertToResponse(newFoodEntity);
    }

    public List<FoodResponse> readFoods(){
        List<FoodEntity> databaseEntries = foodRepository.findAll();
        return databaseEntries.stream().map(object -> convertToResponse(object)).collect(Collectors.toList());
    }
    @Override
    public FoodResponse readFood(String id){
        FoodEntity existingFood = foodRepository.findById(id).orElseThrow(() -> new RuntimeException("Food not found for the id: "+id));
        return convertToResponse(existingFood);
    }

    @Override
    public boolean deleteFile(String publicId) {
        try {
            Map result = cloudinary.uploader()
                    .destroy(publicId, ObjectUtils.emptyMap());

            System.out.println("Cloudinary delete result: " + result);

            return "ok".equals(result.get("result"));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public void deleteFood(String id) {

        FoodEntity food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found for id: " + id));

        if (food.getImagePublicId() != null) {
            deleteFile(food.getImagePublicId());
        }

        foodRepository.delete(food);
    }

    private FoodEntity convertToEntity(FoodRequest request){
        return FoodEntity.builder().name(request.getName())
                .description(request.getDescription())
                .price(request.getPrice())
                .category(request.getCategory()).build();
    }

    private FoodResponse convertToResponse(FoodEntity entity){
        return FoodResponse.builder()
                .id(entity.getId())
                .name(entity.getName())
                .description(entity.getDescription())
                .category(entity.getCategory())
                .price(entity.getPrice())
                .imageUrl(entity.getImageUrl())
                .build();
    }
}