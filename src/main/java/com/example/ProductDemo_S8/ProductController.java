package com.example.ProductDemo_S8;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/products")
public class ProductController {
	
	
	@Autowired
	ProductService ps;
	
	
         @GetMapping("/category/{category}")
         public void getProduct(@PathVariable String Category)
         {
        	 
         }
}
