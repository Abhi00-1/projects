package com.ecommerce.reliable.controller;

import com.ecommerce.reliable.model.User;
import com.ecommerce.reliable.payload.AddressDto;
import com.ecommerce.reliable.service.AddressServiceImpl;
import com.ecommerce.reliable.util.AuthUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AddressController {

    @Autowired
    private AddressServiceImpl addressService;

    @Autowired
    private AuthUtil authUtil;

    @PostMapping("/addresses")
    public ResponseEntity<AddressDto> createAddress(@Valid @RequestBody AddressDto addressDto){
        User user=authUtil.loggedInUser();
        AddressDto savedAddressDto=addressService.createAddress(addressDto,user);
        return new ResponseEntity<>(addressDto, HttpStatus.CREATED);
    }
    @GetMapping("/addresses")
    public ResponseEntity<List<AddressDto>> createAddress(){

        List<AddressDto> addressDtoList=addressService.getAddresses();
        return new ResponseEntity<>(addressDtoList, HttpStatus.OK);
    }

    @GetMapping("/addresses/{addressId}")
    public ResponseEntity<AddressDto> createAddress(@PathVariable Long addressId){

        AddressDto addressDto=addressService.getAddressesById(addressId);
        return new ResponseEntity<>(addressDto, HttpStatus.OK);
    }
    @GetMapping("/user/addresses")
    public ResponseEntity<List<AddressDto>> getUserAddress(){
        User user=authUtil.loggedInUser();

        List<AddressDto> addressDtoList=addressService.getUserAddresses(user);
        return new ResponseEntity<>(addressDtoList, HttpStatus.OK);
    }

    @PutMapping ("/addresses/{addressId}")
    public ResponseEntity<AddressDto> updateAddress(@PathVariable Long addressId,@RequestBody AddressDto addressDto){

        AddressDto updatedAddress=addressService.updateAddress(addressId,addressDto);
        return new ResponseEntity<>(updatedAddress, HttpStatus.OK);
    }
    @DeleteMapping  ("/addresses/{addressId}")
    public ResponseEntity<String> deleteAddress(@PathVariable Long addressId){

        String status=addressService.deleteAddress(addressId);
        return new ResponseEntity<>(status, HttpStatus.OK);
    }
}
