package com.bestpractice.microservice.address;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bestpractice.microservice.user.User;
import com.bestpractice .microservice.user.UserRepository;

import java.util.List;
import java.util.Optional;

@Service
public class AddressService {
    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserRepository userRepository;

    public Address addAddress(Long userId, Address address) {
        User user = userRepository.findById(userId).orElseThrow();
        address.setUser(user);
        return addressRepository.save(address);
    }

    public List<Address> getAddressesByUserId(Long userId) {
        return addressRepository.findByUserId(userId);
    }

    public Optional<Address> getAddress(Long addressId) {
        return addressRepository.findById(addressId);
    }

    public Address updateAddress(Long addressId, Address newData) {
        Address address = addressRepository.findById(addressId).orElseThrow();
        address.setLine1(newData.getLine1());
        address.setCity(newData.getCity());
        address.setState(newData.getState());
        address.setPincode(newData.getPincode());
        return addressRepository.save(address);
    }

    public void deleteAddress(Long addressId) {
        addressRepository.deleteById(addressId);
    }

    public void deleteAllAddressesOfUser(Long userId) {
        addressRepository.deleteByUserId(userId);
    }
}
