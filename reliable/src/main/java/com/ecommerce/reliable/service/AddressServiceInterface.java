package com.ecommerce.reliable.service;

import com.ecommerce.reliable.model.User;
import com.ecommerce.reliable.payload.AddressDto;

import java.util.List;

public interface AddressServiceInterface {
    AddressDto createAddress(AddressDto addressDto, User user);

    List<AddressDto> getAddresses();

    AddressDto getAddressesById(Long addressId);

    List<AddressDto> getUserAddresses(User user);

    AddressDto updateAddress(Long addressId, AddressDto addressDto);

    String deleteAddress(Long addressId);
}
