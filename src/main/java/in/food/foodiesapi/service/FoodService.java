package in.food.foodiesapi.service;

import java.util.List;
import java.util.Map;

import org.springframework.web.multipart.MultipartFile;

import in.food.foodiesapi.dto.CloudinaryUploadResult;
import in.food.foodiesapi.io.FoodRequest;
import in.food.foodiesapi.io.FoodResponse;

public interface FoodService {

    // Uploads image to Cloudinary and returns URL + publicId
	CloudinaryUploadResult uploadFile(MultipartFile file);


    FoodResponse addFood(FoodRequest request, MultipartFile file);

    List<FoodResponse> readFoods();

    FoodResponse readFood(String id);

    // Deletes image from Cloudinary using publicId
    void deleteFile(String publicId);
    
    void deleteFood(String id);

}
