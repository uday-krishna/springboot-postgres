package com.mckesson.price.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mckesson.price.entity.PriceEntity;

@Repository
public interface PriceRepository extends  JpaRepository<PriceEntity, Long> {

}
