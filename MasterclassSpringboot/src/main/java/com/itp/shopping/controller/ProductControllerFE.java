package com.itp.shopping.controller;

import java.security.Principal;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import com.itp.shopping.dto.ProductDTO;
import com.itp.shopping.model.Product;
import com.itp.shopping.service.ProductService;

import lombok.RequiredArgsConstructor;

@Controller
@RequiredArgsConstructor
@RequestMapping("/amazon/web")
public class ProductControllerFE {
	
	@Autowired
	ProductService productService;
	
	private static final Logger logger=Logger.getLogger(ProductControllerFE.class);
	
	@RequestMapping("/test")
	public String test()
	{
		return "virat";
	}
	
	
	@RequestMapping("/showProducts")
	public String showProducts(Model model)
	{
		List<Product> allProducts=productService.getAllProducts();
		model.addAttribute("products",allProducts);
		return "show-products";
		
	}
	
	@RequestMapping("/addProductForm")
	public String saddProductForm(Model model)
	{
		Product product=new Product();
		model.addAttribute("product",product);
		return "add-product-form";
		
	}
	
	@PostMapping("/saveProduct")
	public String saveProduct(@ModelAttribute Product product)
	{
		productService.addProduct1(product);
		//return "confirm";
		return "redirect:/amazon/web/showProducts";
	}
	
	@RequestMapping("/deleteProduct/{prodId}")
	public String addProductForm(@PathVariable int prodId)
	{
		productService.deleteProduct(prodId);
		return "redirect:/amazon/web/showProducts";
		
	}
	
	@RequestMapping("/updateProductForm/{prodId}")
	public String updateProductForm(@PathVariable int prodId,Model model)
	{
		Product productFromDb=productService.getSingleProduct1(prodId);
		model.addAttribute("product",productFromDb);
		return "update-product-form";
	}
	
	@PostMapping("/updateProduct/{prodId}")
	public String saveProduct(@PathVariable int prodId,@ModelAttribute ProductDTO product)
	{
		productService.updateProductFE(prodId,product);
		return "redirect:/amazon/web/showProducts";
	}
	
	@RequestMapping(value = "/403")
	public ModelAndView accesssDenied(Principal user) {

		ModelAndView model = new ModelAndView();

		if (user != null) {
			model.addObject("msg", "Hi " + user.getName() 
			+ ", you do not have permission to access this page!");
		} else {
			model.addObject("msg", 
			    "you do not have permission to access this page!");
		}

		model.setViewName("403");
		return model;

	}

	
}