package com.mckesson.price.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mckesson.price.entity.PriceEntity;
import com.mckesson.price.service.PriceService;

@RestController
@RequestMapping("v1/api/price")
public class PriceController {

	private final PriceService priceService;
	
	@Autowired
	public PriceController(PriceService priceService) {
		this.priceService=priceService;
	}
	
	 @GetMapping
	    public List<PriceEntity> getAllPrices() {
	        return priceService.getAllPrices();
	    }
	 
	 @GetMapping("/{id}")
	    public ResponseEntity<PriceEntity> getPriceById(@PathVariable Long id) {
	        return priceService.getPriceById(id)
	                .map(price -> new ResponseEntity<>(price, HttpStatus.OK))
	                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
	    }

	    @PostMapping
	    public ResponseEntity<PriceEntity> createProduct(@RequestBody PriceEntity price) {
	    	PriceEntity savedPrice = priceService.savePrice(price);
	        return new ResponseEntity<>(savedPrice, HttpStatus.CREATED);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<PriceEntity> updateProduct(@PathVariable Long id, @RequestBody PriceEntity price) {
	    	return priceService.getPriceById(id)
	    	     
	    	        .map(existingPrice -> {
	    	            existingPrice.setName(price.getName());
	    	            existingPrice.setPrice(price.getPrice());
	    	            return priceService.savePrice(existingPrice); // Returns the saved PriceEntity
	    	        })
	    	        
	    	        .map(updatedPrice -> new ResponseEntity<>(updatedPrice, HttpStatus.OK))
	    	       
	    	        .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
	        if (priceService.getPriceById(id).isPresent()) {
	            priceService.deletePrice(id);
	            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
	        } else {
	            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	        }
	    }
	
}
