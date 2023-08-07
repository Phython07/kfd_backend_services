package za.co.cyber.systems.food.ordering.foodorderingservice.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import za.co.cyber.systems.food.ordering.foodorderingservice.dto.ForgotStoreOwnerRequestDto;
import za.co.cyber.systems.food.ordering.foodorderingservice.dto.ForgotStoreOwnerResponse;
import za.co.cyber.systems.food.ordering.foodorderingservice.dto.StoreOwnerLoginRequestDto;
import za.co.cyber.systems.food.ordering.foodorderingservice.dto.StoreOwnerLoginResponseDto;
import za.co.cyber.systems.food.ordering.foodorderingservice.service.FoodOrderingService;

@RestController
@RequestMapping(value = "/food-delivery-service/api/v1")
public class FoodDeliveryLoginController {

    private Logger logger = LoggerFactory.getLogger(FoodDeliveryLoginController.class);
    private final FoodOrderingService foodOrderingService;

    public FoodDeliveryLoginController(FoodOrderingService foodOrderingService) {
        this.foodOrderingService = foodOrderingService;
    }


    @PostMapping(value = "/auth/login",consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<StoreOwnerLoginResponseDto> authenticateStoreOwner(@RequestBody StoreOwnerLoginRequestDto loginDto){

        StoreOwnerLoginResponseDto response = foodOrderingService.findShopByUsername(loginDto.getUsername());//ownerEmail

         logger.info("login response ",response.getMessage());
         return new ResponseEntity<>(response,HttpStatus.OK);
    }

    @PostMapping(value = "/forgot/password",consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ForgotStoreOwnerResponse> forgotStoreOwner(ForgotStoreOwnerRequestDto forgotStoreOwnerRequestDto){

        ForgotStoreOwnerResponse response = ForgotStoreOwnerResponse.builder().message("why did you forget ur pass hehehe, anyway check you email!").build();
        logger.info("forgot password response ",response);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }





}
