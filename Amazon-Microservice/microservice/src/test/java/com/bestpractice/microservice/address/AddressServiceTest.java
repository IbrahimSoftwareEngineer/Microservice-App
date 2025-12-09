
package com.bestpractice.microservice.address;

import com.bestpractice.microservice.user.User;
import com.bestpractice.microservice.user.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class AddressServiceTest {

    @Mock
    private AddressRepository addressRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private AddressService addressService;

    private User user;
    private Address address1;
    private Address address2;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        user = new User("John", "john@example.com", "pass123");
        user.setId(1L);

        address1 = new Address();
        address1.setId(1L);
        address1.setLine1("123 Street");
        address1.setCity("CityA");
        address1.setState("StateA");
        address1.setPincode("111111");
        address1.setUser(user);

        address2 = new Address();
        address2.setId(2L);
        address2.setLine1("456 Street");
        address2.setCity("CityB");
        address2.setState("StateB");
        address2.setPincode("222222");
        address2.setUser(user);
    }

    @Test
    void testAddAddress() {
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(addressRepository.save(address1)).thenReturn(address1);

        Address saved = addressService.addAddress(1L, address1);
        assertEquals("123 Street", saved.getLine1());
    }

    @Test
    void testGetAddressesByUserId() {
        when(addressRepository.findByUserId(1L)).thenReturn(Arrays.asList(address1, address2));

        List<Address> addresses = addressService.getAddressesByUserId(1L);
        assertEquals(2, addresses.size());
    }

    @Test
    void testUpdateAddress() {
        Address newData = new Address();
        newData.setLine1("New Line");
        newData.setCity("New City");
        newData.setState("New State");
        newData.setPincode("999999");

        when(addressRepository.findById(1L)).thenReturn(Optional.of(address1));
        when(addressRepository.save(any(Address.class))).thenReturn(newData);

        Address updated = addressService.updateAddress(1L, newData);
        assertEquals("New Line", updated.getLine1());
        assertEquals("New City", updated.getCity());
    }

    @Test
    void testDeleteAddress() {
        doNothing().when(addressRepository).deleteById(1L);
        addressService.deleteAddress(1L);
        verify(addressRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteAllAddressesOfUser() {
        doNothing().when(addressRepository).deleteByUserId(1L);
        addressService.deleteAllAddressesOfUser(1L);
        verify(addressRepository, times(1)).deleteByUserId(1L);
    }
}
