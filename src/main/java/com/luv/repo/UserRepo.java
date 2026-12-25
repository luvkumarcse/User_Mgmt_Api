package com.luv.repo;

import com.luv.dto.UserDto;
import com.luv.entities.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<UserEntity,Integer> {

     UserEntity findByEmailAndPwd(String email,String pwd);

     UserEntity findByEmail(String email);
}
