//package com.itp.shopping.controller;
//
//import java.util.List;
//
//import org.apache.log4j.Logger;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.data.domain.Page;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import com.itp.shopping.dto.ProductDTO;
//import com.itp.shopping.model.Product;
//import com.itp.shopping.model.Rating;
//import com.itp.shopping.service.ProductService;
//
//import jakarta.validation.Valid;
//import lombok.RequiredArgsConstructor;
//
//@RestController
//@RequiredArgsConstructor
//@RequestMapping("/amazon/product")
//public class ProductController {
//
////	private ProductService productService;							//option 1
////	
////	public  ProductController(ProductService productService)
////	{
////		this.productService=productService;
////	}
//	
//
//	//private final ProductService productService;					//option 2  - more controll over the object
//	
//	@Autowired
//	ProductService productService;
//	
//	private static final Logger logger=Logger.getLogger(ProductController.class);
//	
//	@RequestMapping("/addProduct")
//	public String addProduct()
//	{
//		Product product=new Product();
//		product.setCategory("men's clothing");
//		product.setDescription("Your perfect pack for everyday use and walks in the forest.");
//		product.setImage("https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png");
//		product.setPrice(109.95);
//		
////		Rating rating1=new Rating(3.9,120);
////		product.setRating(rating1);
//		
//		product.setRating(Rating.builder()
//				.rate(3.9)
//				.count(120)
//				.build());
//		
//		product.setTitle("Foldsack No. 1 Backpack, Fits 15 Laptops");
//		
//		productService.addProduct(product);
//		
//		return "Product Added Successfully";	
//	}
//	
//	@RequestMapping("/addProduct1")
//	public Product addProduct1()
//	{
//		Product product=new Product();
//		product.setCategory("men's clothing");
//		product.setDescription("Your perfect pack for everyday use and walks in the forest.");
//		product.setImage("https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png");
//		product.setPrice(109.95);
//		
////		Rating rating1=new Rating(3.9,120);
////		product.setRating(rating1);
//		
//		product.setRating(Rating.builder()
//				.rate(3.9)
//				.count(120)
//				.build());
//		
//		product.setTitle("Foldsack No. 1 Backpack, Fits 15 Laptops");
//		
//		Product savedProduct=productService.addProduct1(product);
//		
//		return savedProduct;	
//	}
//	
//	
//	@RequestMapping("/addProduct2")
//	public ResponseEntity<Product> addProduct2()
//	{
//		Product product=new Product();
//		product.setCategory("men's clothing");
//		product.setDescription("Your perfect pack for everyday use and walks in the forest.");
//		product.setImage("https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_t.png");
//		product.setPrice(109.95);
//		
////		Rating rating1=new Rating(3.9,120);
////		product.setRating(rating1);
//		
//		product.setRating(Rating.builder()
//				.rate(3.9)
//				.count(120)
//				.build());
//		
//		product.setTitle("Foldsack No. 1 Backpack, Fits 15 Laptops");
//		
//		Product savedProduct=productService.addProduct1(product);
//		
//		return new ResponseEntity<Product>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	@RequestMapping("/addProductByRequestParam")
//	public ResponseEntity<Product> addProductByPathVariable(
//			@RequestParam("a") String myCategory,
//			@RequestParam("b") String myDesc,
//			@RequestParam("c") String myImage,
//			@RequestParam("d") double myPrice,
//			@RequestParam("e") double myRate,
//			@RequestParam("f") int myCount,
//			@RequestParam("g") String myTitle)
//		
//	{
//		Product product=new Product();
//		product.setCategory(myCategory);
//		product.setDescription(myDesc);
//		product.setImage(myImage);
//		product.setPrice(myPrice);
//
//		
//		product.setRating(Rating.builder()
//				.rate(myRate)
//				.count(myCount)
//				.build());
//		
//		product.setTitle(myTitle);
//		
//		Product savedProduct=productService.addProduct1(product);
//		
//		return new ResponseEntity<Product>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	
//	@RequestMapping("/addProductByRequestParam1")
//	public ResponseEntity<Product> addProductByPathVariable1(
//			@RequestParam("myCategory") String myCategory,
//			@RequestParam("myDesc") String myDesc,
//			@RequestParam("myImage") String myImage,
//			@RequestParam("myPrice") double myPrice,
//			@RequestParam("myRate") double myRate,
//			@RequestParam("myCount") int myCount,
//			@RequestParam("myTitle") String myTitle)
//		
//	{
//		Product product=new Product();
//		product.setCategory(myCategory);
//		product.setDescription(myDesc);
//		product.setImage(myImage);
//		product.setPrice(myPrice);
//
//		
//		product.setRating(Rating.builder()
//				.rate(myRate)
//				.count(myCount)
//				.build());
//		
//		product.setTitle(myTitle);
//		
//		Product savedProduct=productService.addProduct1(product);
//		
//		return new ResponseEntity<Product>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	
//	@RequestMapping("/addProductByRequestParam2")
//	public ResponseEntity<Product> addProductByPathVariable2(
//			@RequestParam String myCategory,
//			@RequestParam String myDesc,
//			@RequestParam String myImage,
//			@RequestParam double myPrice,
//			@RequestParam double myRate,
//			@RequestParam int myCount,
//			@RequestParam String myTitle)
//		
//	{
//		Product product=new Product();
//		product.setCategory(myCategory);
//		product.setDescription(myDesc);
//		product.setImage(myImage);
//		product.setPrice(myPrice);
//
//		
//		product.setRating(Rating.builder()
//				.rate(myRate)
//				.count(myCount)
//				.build());
//		
//		product.setTitle(myTitle);
//		
//		Product savedProduct=productService.addProduct1(product);
//		
//		return new ResponseEntity<Product>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	
//	@RequestMapping("/addProductByPathVariableNew/{a}/{b}/{c}/{d}/{e}/{f}/{g}")
//	public ResponseEntity<Product> addProductByPathVariableNew(
//			@PathVariable("a") String myCategory,
//			@PathVariable("b") String myDesc,
//			@PathVariable("c") String myImage,
//			@PathVariable("d") double myPrice,
//			@PathVariable("e") double myRate,
//			@PathVariable("f") int myCount,
//			@PathVariable("g") String myTitle)
//		
//	{
//		Product product=new Product();
//		product.setCategory(myCategory);
//		product.setDescription(myDesc);
//		product.setImage(myImage);
//		product.setPrice(myPrice);
//
//		
//		product.setRating(Rating.builder()
//				.rate(myRate)
//				.count(myCount)
//				.build());
//		
//		product.setTitle(myTitle);
//		
//		Product savedProduct=productService.addProduct1(product);
//		
//		return new ResponseEntity<Product>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	
//	@RequestMapping("/addProductByPathVariableNew1/{myCategory}/{myDesc}/{myImage}/{myPrice}/{myRate}/{myCount}/{myTitle}")
//	public ResponseEntity<Product> addProductByPathVariableNew1(
//			@PathVariable String myCategory,
//			@PathVariable String myDesc,
//			@PathVariable String myImage,
//			@PathVariable double myPrice,
//			@PathVariable double myRate,
//			@PathVariable int myCount,
//			@PathVariable String myTitle)
//		
//	{
//		Product product=new Product();
//		product.setCategory(myCategory);
//		product.setDescription(myDesc);
//		product.setImage(myImage);
//		product.setPrice(myPrice);
//
//		
//		product.setRating(Rating.builder()
//				.rate(myRate)
//				.count(myCount)
//				.build());
//		
//		product.setTitle(myTitle);
//		
//		Product savedProduct=productService.addProduct1(product);
//		
//		return new ResponseEntity<Product>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	
//	@PostMapping("/addMultipleProducts")
//	public ResponseEntity<List<Product>> addMultipleProducts(@RequestBody List<Product> products)	
//	{		
//		List<Product> savedProducts=productService.addProducts(products);
//		return new ResponseEntity<List<Product>>(savedProducts,HttpStatus.CREATED);	
//	}
//	
//	@PostMapping("/addProductByRequestBody")
//	public ResponseEntity<Product> addProductByRequestBody(@RequestBody Product product)	
//	{		
//		Product savedProduct=productService.addProduct1(product);
//		return new ResponseEntity<Product>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	
//	@PostMapping("/addProductByDTO")
//	public ResponseEntity<ProductDTO> addProductByDTO(@RequestBody ProductDTO productDTO)	
//	{		
//		ProductDTO savedProduct=productService.addProductByDTO(productDTO);
//		return new ResponseEntity<ProductDTO>(savedProduct,HttpStatus.CREATED);	
//	}
//	
//	@PostMapping("/addProductByDTOValidation")
//	public ResponseEntity<ProductDTO> addProductByDTOValidation(@Valid @RequestBody ProductDTO productDTO)	
//	{		
//		logger.info("Controller Received Request to Add Product "+productDTO.getTitle());
//		ProductDTO savedProduct=productService.addProductByDTO(productDTO);
//		return new ResponseEntity<ProductDTO>(savedProduct,HttpStatus.CREATED);	
//	}
//	//Get API (for reading data)
//	
//	@GetMapping("/getAllProducts")
//	public ResponseEntity<List<Product>> getAllProducts()	
//	{		
//		List<Product> savedProducts=productService.getAllProducts();
//		return new ResponseEntity<List<Product>>(savedProducts,HttpStatus.OK);	
//	}
//	
//	@GetMapping("/getSingleProduct/{prodId}")
//	public ResponseEntity<?> getSingleProduct(@PathVariable int prodId )	
//	{		
//		Product product=null;
//		try
//		{
//		product=productService.getSingleProduct1(prodId);
//		}
//		catch(RuntimeException ex)
//		{
//			return new ResponseEntity<String>(ex.getMessage(),HttpStatus.BAD_REQUEST);
//		}
//		return new ResponseEntity<Product>(product,HttpStatus.OK);	
//	}
//	
//	@GetMapping("/getSingleProduct1/{prodId}")
//	public ResponseEntity<?> getSingleProduct1(@PathVariable int prodId )	
//	{		
//		Product product=productService.getSingleProduct1(prodId);
//	
//		return new ResponseEntity<Product>(product,HttpStatus.OK);	
//	}
//	
//	@GetMapping("/getProductByCategory/{prodCategory}")
//	public ResponseEntity<List<Product>> getProductByCategory(@PathVariable String prodCategory )	
//	{		
//		List<Product> products=productService.getProductByCategory(prodCategory);
//	
//		return new ResponseEntity<List<Product>>(products,HttpStatus.OK);	
//	}
//	
//	
//	@GetMapping("/getProductByPriceLessThan/{prodBasePrice}")
//	public ResponseEntity<List<Product>> getProductByPriceLessThan(@PathVariable double prodBasePrice )	
//	{		
//		List<Product> products=productService.getProductByPriceLessThan(prodBasePrice);
//	
//		return new ResponseEntity<List<Product>>(products,HttpStatus.OK);	
//	}
//	
//	
//	@GetMapping("/getAllProductsByPagination/{pageNumber}/{pageSize}")
//	public ResponseEntity<Page<Product>> getAllProductsByPagination(@PathVariable int pageNumber, @PathVariable int pageSize )	
//	{		
//		Page<Product> savedProducts=productService.getAllProductsByPagination(pageNumber,pageSize);
//		return new ResponseEntity<Page<Product>>(savedProducts,HttpStatus.OK);	
//	}
//	
//	@GetMapping("/getAllProductsBySortAndPagination/{fieldName}/{pageNumber}/{pageSize}")
//	public ResponseEntity<Page<Product>> getAllProductsBySortAndPagination(@PathVariable String fieldName, @PathVariable int pageNumber, @PathVariable int pageSize )	
//	{		
//		Page<Product> savedProducts=productService.getAllProductsBySortAndPagination(fieldName,pageNumber,pageSize);
//		return new ResponseEntity<Page<Product>>(savedProducts,HttpStatus.OK);	
//	}
//	
//	@DeleteMapping("/deleteProduct/{prodId}")
//	public ResponseEntity<String> deleteProduct(@PathVariable int prodId )	
//	{
//		productService.deleteProduct(prodId);
//		return new ResponseEntity<String>("Product with ID " +prodId+ " deleted successfuly",HttpStatus.OK) ;
//	}
//	
//	@PutMapping("/updateProduct/{prodId}")
//	public ResponseEntity<ProductDTO> updateProduct(@PathVariable int prodId, @RequestBody ProductDTO newValues )	
//	{
//		ProductDTO updatedProduct=productService.updateProduct(prodId,newValues);
//		return new ResponseEntity<ProductDTO>(updatedProduct,HttpStatus.OK) ;
//	}
//	
//	
//}
//
//
//// http://localhost:8085/amazon/product/addProduct/addProduct
//
///*
//
//{
//"pid": 11,
//"title": "amsung 49-Inch CHG90 144Hz",
//"price": 100.0,
//"description": "49 INCH SUPER ULTRAWIDE 32:9 CURVED GAMING MONITOR",
//"category": "electronics",
//"image": "testimage",
//"rating": {
//    "rid": 11,
//    "rate": 4.5,
//    "count": 999
//}
//}*/
