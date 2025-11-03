package com.mckesson.price.serviceimpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mckesson.price.entity.PriceEntity;
import com.mckesson.price.repository.PriceRepository;
import com.mckesson.price.service.PriceService;

@Service
public class PriceServiceImpl implements PriceService {

	private final PriceRepository priceRepository;
	
	  @Autowired
	    public PriceServiceImpl(PriceRepository priceRepository) {
	        this.priceRepository = priceRepository;
	    }
	@Override
	public List<PriceEntity> getAllPrices() {
		
		return priceRepository.findAll();
	}

	@Override
	public Optional<PriceEntity> getPriceById(Long id) {
		
		return priceRepository.findById(id);
	}

	@Override
	public PriceEntity savePrice(PriceEntity price) {
		
		return priceRepository.save(price);
	}

	@Override
	public void deletePrice(Long id) {
		priceRepository.deleteById(id);

	}

}
