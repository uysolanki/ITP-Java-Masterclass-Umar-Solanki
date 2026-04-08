package com.itp.shopping.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
@Builder
public class ProductDTO {
	
	@Size(min = 6, max = 100, message = "Title must be between 6 and 100 characters") 
    private String title;
    
	
	@Min(value = 1, message = "Price must be at least 1") 
	@Max(value = 5000, message = "Price must be less than or equal to 5,000") 
	private double price;
	
	@Size(min = 6, max = 500, message = "Title must be between 6 and 100 characters") 
    private String description;
	
	@NotBlank
    private String category;
	
	@NotBlank
    private String image;
   
    private RatingDTO rating;
    
}
