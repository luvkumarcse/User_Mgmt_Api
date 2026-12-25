package com.luv.repo;

import com.luv.entities.CityEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CityRepo extends JpaRepository<CityEntity,Integer> {
}
