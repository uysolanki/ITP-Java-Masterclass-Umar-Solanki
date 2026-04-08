package com.itp.shopping.service;

import java.util.List;
import java.util.Optional;

import org.apache.log4j.Logger;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.itp.shopping.dto.ProductDTO;
import com.itp.shopping.model.Product;
import com.itp.shopping.model.Rating;
import com.itp.shopping.repository.ProductRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductService {

//	private ProductRepository productRepo;							//option 1
//	
//	public  ProductService( ProductRepository productRepo)
//	{
//		this.productRepo=productRepo;
//	}
	

//	private final ProductRepository productRepo;					//option 2  - more controll over the object
	
	@Autowired
	ProductRepository productRepo;
	
	@Autowired
	ModelMapper modelMapper;
	
	private static final Logger logger=Logger.getLogger(ProductService.class);
	
	public void addProduct(Product product) {
		productRepo.save(product);		//void
		
	}

	public Product addProduct1(Product product) {
		return productRepo.save(product);
		
	}

	public List<Product> addProducts(List<Product> products) {
		return productRepo.saveAll(products);
	}

	public List<Product> getAllProducts() {
		return productRepo.findAll();
	}

	public Product getSingleProduct(int prodId) {
		Optional<Product> prodFromDB=productRepo.findById(prodId);
		Product product=null;
		if(prodFromDB.isPresent())
		{
			product=prodFromDB.get();
		}
		return product;
	}
	
	public Product getSingleProduct1(int prodId) throws RuntimeException
	{
		Product product=null;
		if(productRepo.existsById(prodId))
			product=productRepo.findById(prodId).get();
		else
			throw new RuntimeException("Product with ID "+prodId+ " does not exist in the Database");
		
		return product;
	}

	public List<Product> getProductByCategory(String prodCategory) {
		List<Product> products=productRepo.findByCategory(prodCategory);
		return products;
	}

	public List<Product> getProductByPriceLessThan(double prodBasePrice) {
		return productRepo.findByPriceLessThanEqual(prodBasePrice);
	}

	public Page<Product> getAllProductsByPagination(int pageNumber, int pageSize) {
		return productRepo.findAll(PageRequest.of(pageNumber, pageSize));
	}

	public Page<Product> getAllProductsBySortAndPagination(String fieldName, int pageNumber, int pageSize) {
		return productRepo.findAll(PageRequest.of(pageNumber, pageSize).withSort(Sort.by(Sort.Direction.ASC,fieldName)));
	}

	public ProductDTO addProductByDTO(ProductDTO productDTO) {
		logger.info("Service Receive Received Request to Add Product "+productDTO.getTitle());
        Product product = modelMapper.map(productDTO, Product.class);
        Product savedProduct=productRepo.save(product);
        return modelMapper.map(savedProduct, ProductDTO.class);
	}

	public void deleteProduct(int prodId) {
		if(productRepo.existsById(prodId))
			productRepo.deleteById(prodId);
		else
			throw new RuntimeException("Product with ID "+prodId+ " does not exist in the Database");
	}

	public ProductDTO updateProduct(int prodId, ProductDTO newValues) {
		if(productRepo.existsById(prodId))
			{
			Product productFromDB=getSingleProduct(prodId);
			
			productFromDB.setCategory(newValues.getCategory());
			productFromDB.setDescription(newValues.getDescription());
			productFromDB.setImage(newValues.getImage());
			productFromDB.setPrice(newValues.getPrice());
			productFromDB.setRating(Rating.builder()
					.rate(newValues.getRating().getRate())
					.count(newValues.getRating().getCount())
					.build());
			productFromDB.setTitle(newValues.getTitle());
			
			Product savedProduct=productRepo.save(productFromDB);
			return modelMapper.map(savedProduct, ProductDTO.class);
			}
		else
			throw new RuntimeException("Product with ID "+prodId+ " does not exist in the Database");
	}
	
	
	public ProductDTO updateProductFE(int prodId, ProductDTO newValues) {
		if(productRepo.existsById(prodId))
			{
			Product productFromDB=getSingleProduct(prodId);
			
			productFromDB.setCategory(newValues.getCategory());
			productFromDB.setDescription(newValues.getDescription());
			productFromDB.setImage(newValues.getImage());
			productFromDB.setPrice(newValues.getPrice());
			productFromDB.setTitle(newValues.getTitle());
			
			Product savedProduct=productRepo.save(productFromDB);
			return modelMapper.map(savedProduct, ProductDTO.class);
			}
		else
			throw new RuntimeException("Product with ID "+prodId+ " does not exist in the Database");
	}
	
	

}
