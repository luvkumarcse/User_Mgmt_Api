package com.luv.repo;

import com.luv.entities.CountryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepo extends JpaRepository<CountryEntity,Integer> {
}
