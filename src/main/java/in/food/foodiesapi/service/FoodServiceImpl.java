package in.food.foodiesapi.service;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import in.food.foodiesapi.dto.CloudinaryUploadResult;
import in.food.foodiesapi.entity.FoodEntity;
import in.food.foodiesapi.io.FoodRequest;
import in.food.foodiesapi.io.FoodResponse;
import in.food.foodiesapi.repository.FoodRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service

public class FoodServiceImpl implements FoodService {

	@Autowired
    private  Cloudinary cloudinary;
    
	@Autowired
    private  FoodRepository foodRepository;

	@Override
	public CloudinaryUploadResult uploadFile(MultipartFile file) {

	    try {
	        Map uploadResult = cloudinary.uploader().upload(
	                file.getBytes(),
	                ObjectUtils.asMap("folder", "foodies")
	        );

	        return new CloudinaryUploadResult(
	                uploadResult.get("secure_url").toString(),
	                uploadResult.get("public_id").toString()
	        );

	    } catch (IOException e) {
	        throw new RuntimeException("Cloudinary upload failed", e);
	    }
	}


    
	@Override
	public FoodResponse addFood(FoodRequest request, MultipartFile file) {

	    FoodEntity foodEntity = convertToEntity(request);

	    CloudinaryUploadResult uploadResult = uploadFile(file);

	    foodEntity.setImageUrl(uploadResult.getImageUrl());
	    foodEntity.setImagePublicId(uploadResult.getPublicId());

	    foodEntity = foodRepository.save(foodEntity);

	    return convertToResponse(foodEntity);
	}


    
    @Override
    public List<FoodResponse> readFoods(){
    	List<FoodEntity> databaseEntries = foodRepository.findAll();
    	
    	return databaseEntries.stream().map(object -> convertToResponse(object)).collect(Collectors.toList());
    	
    }
    
    @Override
    public FoodResponse readFood(String id) {
    	 FoodEntity existingFood = foodRepository.findById(id).orElseThrow(()-> new RuntimeException("Food not found for the id :" + id));
    	 return convertToResponse(existingFood);
    }
    
    @Override
    public void deleteFile(String publicId) {
        try {
            cloudinary.uploader().destroy(
                    publicId,
                    ObjectUtils.asMap("invalidate", true)
            );
        } catch (Exception e) {
            throw new RuntimeException("Failed to delete image from Cloudinary", e);
        }
    }
    
    @Override
    public void deleteFood(String id) {

        FoodEntity food = foodRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Food not found"));

        if (food.getImagePublicId() != null) {
            deleteFile(food.getImagePublicId());
        }

        foodRepository.deleteById(id);
    }



    
    private FoodEntity convertToEntity(FoodRequest request) {
    	return FoodEntity.builder().name(request.getName())
    			.description(request.getDescription())
    			.category(request.getCategory())
    			.price(request.getPrice()).build();
    }
    
    private FoodResponse convertToResponse(FoodEntity entity) {
        return FoodResponse.builder()
            .id(entity.getId())
            .name(entity.getName())
            .description(entity.getDescription())
            .category(entity.getCategory())
            .price(entity.getPrice())
            .imageUrl(entity.getImageUrl())
            .imagePublicId(entity.getImagePublicId()) 
            .build();
    }

    
    
}
