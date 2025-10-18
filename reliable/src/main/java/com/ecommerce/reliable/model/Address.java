package com.ecommerce.reliable.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="addresses")
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    @NotBlank
    @Size(min=3,message = "street must be least 3 characters")
    private String street;

    @NotBlank
    @Size(min=3,message = "Building Name must be least 3 characters")
    private String buildingName;
    @NotBlank
    @Size(min=3,message = "City Name must be least 3 characters")
    private String city;

    @NotBlank
    @Size(min=3,message = "State Name must be least 3 characters")
    private String state;

    @NotBlank
    @Size(min=3,message = "Country Name must be least 3 characters")
    private String country;

    @NotBlank
    @Size(min=5,message = "Pincode must be least 6 characters")
    private String pincode;

    @ManyToOne
    @JoinColumn(name="user_id")

    private User user;

    public Address(Long addressId, String buildingName, String city, String country, String pincode, String state, String street) {
        this.addressId = addressId;
        this.buildingName = buildingName;
        this.city = city;
        this.country = country;
        this.pincode = pincode;
        this.state = state;
        this.street = street;
    }

    public Address() {
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Long getAddressId() {
        return addressId;
    }

    public void setAddressId(Long addressId) {
        this.addressId = addressId;
    }

    public String getBuildingName() {
        return buildingName;
    }

    public void setBuildingName(String buildingName) {
        this.buildingName = buildingName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getStreet() {
        return street;
    }

    public void setStreet(String street) {
        this.street = street;
    }


}
