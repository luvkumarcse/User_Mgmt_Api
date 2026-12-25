package com.luv.repo;

import com.luv.entities.StateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StateRepo extends JpaRepository<StateEntity,Integer> {
}
