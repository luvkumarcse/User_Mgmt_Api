package com.luv.controller;

import com.luv.dto.ApiResponse;
import com.luv.dto.QuoteApiResponseDto;
import com.luv.dto.ResetPwdDto;
import com.luv.dto.UserDto;
import com.luv.service.UserService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@Controller
@AllArgsConstructor
@Slf4j
public class UserRestController {
    private UserService userService;

    @GetMapping("/")
    public String index(Model model){

        return "index";

    }

//    @PostMapping("/user")
//    public ResponseEntity<ApiResponse<String>> registerUser(@RequestBody UserDto userDto) {
//        ApiResponse<String> response = new ApiResponse<>();
//        boolean isRegistered = userService.register(userDto);
//        if (isRegistered) {
//            response.setStatus(200);
//            response.setMessage("Registration successfull");
//            response.setData("SUCCESS");
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        } else {
//            response.setStatus(500);
//            response.setMessage("Failed to register");
//            response.setData("FAILED");
//            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
//    @PostMapping("/login")
//    public ResponseEntity<ApiResponse<UserDto>> login(@RequestBody UserDto userDto){
//        UserDto user=this.userService.login(userDto.getEmail(),userDto.getPwd());
//        ApiResponse response=new ApiResponse();
//        if(user!=null){
//            response.setStatus(200);
//            response.setMessage("login successfull");
//            response.setData(user);
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        }else{
//            response.setStatus(401);
//            response.setMessage("Invalid Credentials");
//            response.setData(null);
//            return new ResponseEntity<>(response, HttpStatus.UNAUTHORIZED);
//        }
//    }
//    @PostMapping("/resetPwd")
//    public ResponseEntity<ApiResponse<String>> resetPwd(@RequestBody ResetPwdDto resetPwdDto) {
//        ApiResponse<String> response = new ApiResponse<>();
//        boolean isPwdUpdated = userService.resetPwd(resetPwdDto);
//        if (isPwdUpdated) {
//            response.setStatus(200);
//            response.setMessage("Pwd updated successfully");
//            response.setData("SUCCESS");
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        } else {
//            response.setStatus(400);
//            response.setMessage("Record not found");
//            response.setData("FAILED");
//            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
//        }
//    }
//    @GetMapping("/quote")
//    public ResponseEntity<ApiResponse<QuoteApiResponseDto>> getQuotation() {
//        log.info("exection started*******************");
//        ApiResponse<QuoteApiResponseDto> response = new ApiResponse<>();
//        QuoteApiResponseDto quote = userService.getQuote();
//        if (quote != null) {
//            response.setStatus(200);
//            response.setMessage("Quote Fetched successfully");
//            response.setData(quote);
//            return new ResponseEntity<>(response, HttpStatus.OK);
//        } else {
//            response.setStatus(500);
//            response.setMessage("Quote Fetching Failed");
//            response.setData(null);
//            return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
//        }
//    }
}
