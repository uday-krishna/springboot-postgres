package com.mckesson.price.service;

import java.util.List;
import java.util.Optional;


import com.mckesson.price.entity.PriceEntity;

public interface PriceService  {
	List<PriceEntity> getAllPrices();
	Optional<PriceEntity> getPriceById(Long id);
	PriceEntity savePrice(PriceEntity product);
    void deletePrice(Long id);

}
