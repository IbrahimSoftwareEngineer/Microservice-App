package com.bestpractice.microservice.address;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class AddressController {

    @Autowired
    private AddressService addressService;

    @PostMapping("/users/{userId}/addresses")
    public Address addAddress(@PathVariable Long userId, @RequestBody Address address) {
        return addressService.addAddress(userId, address);
    }

    @GetMapping("/users/{userId}/addresses")
    public List<Address> getAllAddresses(@PathVariable Long userId) {
        return addressService.getAddressesByUserId(userId);
    }

    @GetMapping("/addresses/{addressId}")
    public Address getAddress(@PathVariable Long addressId) {
        return addressService.getAddress(addressId).orElseThrow();
    }

    @PutMapping("/addresses/{addressId}")
    public Address updateAddress(@PathVariable Long addressId, @RequestBody Address address) {
        return addressService.updateAddress(addressId, address);
    }

    @DeleteMapping("/addresses/{addressId}")
    public void deleteAddress(@PathVariable Long addressId) {
        addressService.deleteAddress(addressId);
    }

    @DeleteMapping("/users/{userId}/addresses")
    public void deleteAllAddresses(@PathVariable Long userId) {
        addressService.deleteAllAddressesOfUser(userId);
    }
}
