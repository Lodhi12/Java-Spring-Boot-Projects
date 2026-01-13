package pk.ammarlodhi.foodsapi.controller;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import pk.ammarlodhi.foodsapi.io.FoodRequest;
import pk.ammarlodhi.foodsapi.io.FoodResponse;
import pk.ammarlodhi.foodsapi.service.FoodService;

import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/foods")
@CrossOrigin("*")
public class FoodController {
    private final FoodService foodService;
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public FoodResponse addFood(
        @RequestPart("food") FoodRequest request,
        @RequestPart("file") MultipartFile file
    ) {
        return foodService.addFood(request, file);
    }
    @GetMapping
    public List<FoodResponse> readFoods(){
        return foodService.readFoods();
    }
    @GetMapping("/{id}")
    public FoodResponse readFood(@PathVariable String id){
        return foodService.readFood(id);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteFood(@PathVariable String id) {
        foodService.deleteFood(id);
    }
}
