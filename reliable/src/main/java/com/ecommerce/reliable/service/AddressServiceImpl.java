package com.ecommerce.reliable.service;

import com.ecommerce.reliable.exceptions.ResourceNotFoundException;
import com.ecommerce.reliable.model.Address;
import com.ecommerce.reliable.model.User;
import com.ecommerce.reliable.payload.AddressDto;
import com.ecommerce.reliable.repository.AddressRepository;
import com.ecommerce.reliable.repository.UserRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class AddressServiceImpl implements AddressServiceInterface{

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private AddressRepository addressRepository;
    @Autowired
    private UserRepository userRepository;
    @Override
    public AddressDto createAddress(AddressDto addressDto, User user) {
        Address address=modelMapper.map(addressDto,Address.class);
        List<Address> addressList=user.getAddresses();
        addressList.add(address);
        user.setAddresses(addressList);

        address.setUser(user);
        Address savedAddress=addressRepository.save(address);

        return modelMapper.map(savedAddress,AddressDto.class);
    }

    @Override
    public List<AddressDto> getAddresses() {
        List<Address> addressList=addressRepository.findAll();
        return addressList.stream().map(address -> modelMapper.map(address,AddressDto.class))
                 .toList();
    }

    @Override
    public AddressDto getAddressesById(Long addressId) {
        Address address=addressRepository.findById(addressId).orElseThrow(()->new ResourceNotFoundException("Address","addressId",addressId));
        return modelMapper.map(address,AddressDto.class);
    }

    @Override
    public List<AddressDto> getUserAddresses(User user) {
        List<Address> addressList=user.getAddresses();
        return addressList.stream().map(
                address -> modelMapper.map(address,AddressDto.class)
        ).toList();
    }

    @Override
    public AddressDto updateAddress(Long addressId, AddressDto addressDto) {
        Address address=addressRepository.findById(addressId).orElseThrow(()->new ResourceNotFoundException("Address","addressId",addressId));
        address.setStreet(addressDto.getStreet());
        address.setBuildingName(addressDto.getBuildingName());
        address.setCity(addressDto.getCity());
        address.setCountry(addressDto.getCountry());
        address.setPincode(addressDto.getPincode());
        address.setState(addressDto.getState());
        Address updatedAddress=addressRepository.save(address);
        User user=address.getUser();
        user.getAddresses().removeIf(address1 -> address1.getAddressId().equals(addressId));
        user.getAddresses().add(updatedAddress);
        userRepository.save(user);
        return modelMapper.map(updatedAddress,AddressDto.class);
    }

    @Override
    public String deleteAddress(Long addressId) {
        Address address=addressRepository.findById(addressId).orElseThrow(()->new ResourceNotFoundException("Address","addressId",addressId));
        User user=address.getUser();
        user.getAddresses().removeIf(address1 -> address1.getAddressId().equals(addressId));
        userRepository.save(user);
        addressRepository.deleteById(addressId);
        return "Address deleted with addressId "+addressId+" successfully";
    }
}
