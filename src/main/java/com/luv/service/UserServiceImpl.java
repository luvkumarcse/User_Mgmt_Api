package com.luv.service;

import com.luv.dto.QuoteApiResponseDto;
import com.luv.dto.ResetPwdDto;
import com.luv.dto.UserDto;
import com.luv.entities.CityEntity;
import com.luv.entities.CountryEntity;
import com.luv.entities.StateEntity;
import com.luv.entities.UserEntity;
import com.luv.repo.CityRepo;
import com.luv.repo.CountryRepo;
import com.luv.repo.StateRepo;
import com.luv.repo.UserRepo;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Random;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService{
    private UserRepo userRepo;

    private CountryRepo countryRepo;

    private StateRepo stateRepo;

    private CityRepo cityRepo;

    private ModelMapper mapper;

    private EmailService emailService;

    private RestClient restClient;

    @Override
    public boolean register(UserDto userDto) {
        UserEntity user = mapper.map(userDto, UserEntity.class);

        user.setPwd(generateRandomPwd(5));
        user.setPwd_updated("NO");

        CountryEntity country = countryRepo.findById(userDto.getCountryId()).orElseThrow();
        StateEntity state = stateRepo.findById(userDto.getStateId()).orElseThrow();
        CityEntity city = cityRepo.findById(userDto.getCityId()).orElseThrow();

        user.setCountry(country);
        user.setState(state);
        user.setCity(city);

        UserEntity savedUser = userRepo.save(user);

        if (savedUser.getUserId() != null) {
            String subject = "Your Account Created";
            String body = "<h2> Your Temporary Pwd :"+ user.getPwd();
            return emailService.sendEmail(subject, body, userDto.getEmail());
        }
        return false;
    }

    @Override
    public UserDto login(String email, String pwd) {
        UserEntity userEntity = this.userRepo.findByEmailAndPwd(email,pwd);
        if(userEntity!=null){
            return mapper.map(userEntity,UserDto.class);
        }
        return null;
    }

    @Override
    public boolean resetPwd(ResetPwdDto resetPwdDto) {
        UserEntity userEntity= this.userRepo.findByEmail(resetPwdDto.getEmail());
        if(userEntity!=null){
            userEntity.setPwd(resetPwdDto.getNewPwd());
            userEntity.setPwd_updated("Yes");
            this.userRepo.save(userEntity);
            return true;
        }
        return false;
    }

    @Override
    public QuoteApiResponseDto getQuote() {
        String apiUrl = "https://dummyjson.com/quotes/random";
        return restClient.get()
                .uri(apiUrl)
                .retrieve()
                .body(QuoteApiResponseDto.class);
    }


    private String generateRandomPwd(int pwdLength) {
        Random random = new Random();
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZ123456789";
        StringBuilder buffer = new StringBuilder(pwdLength);
        for (int i = 0; i < pwdLength; i++) {
            int randomIndex = random.nextInt(chars.length());
            char ch = chars.charAt(randomIndex);
            buffer.append(ch);
        }
        return buffer.toString();
    }
}
