package com.example.product.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.example.product.Models.Product;


@Controller
public class ProductController {
	
	@GetMapping("/product")
	public String getProduct(Model model) {
		Product product = new Product(1,"Biscuit",(float)45.3);
		Product product2 = new Product(2,"Cookies",(float)52.3);
		model.addAttribute("product",product);
		model.addAttribute("product2",product2);
		return "product";
		
	}
}