package com.spring.rest.model.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.rest.model.entity.Region;

public interface RegionRepo extends JpaRepository<Region, Integer> {

}
