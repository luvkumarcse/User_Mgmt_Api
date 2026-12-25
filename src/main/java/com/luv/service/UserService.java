package com.luv.service;

import com.luv.dto.QuoteApiResponseDto;
import com.luv.dto.ResetPwdDto;
import com.luv.dto.UserDto;

public interface UserService {
     boolean register(UserDto userDto);

     UserDto login(String email,String pwd);

     boolean resetPwd(ResetPwdDto resetPwdDto);

     QuoteApiResponseDto getQuote();



}
