package in.food.foodiesapi.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CloudinaryUploadResult {

    @NotBlank(message = "Image URL is required")
    private String imageUrl;

    @NotBlank(message = "Public ID is required")
    private String publicId;
}
