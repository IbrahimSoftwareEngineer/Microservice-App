package com.bestpractice.microservice.address;



import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Optional;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(AddressController.class)
class AddressControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private AddressService addressService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void testGetAllAddresses() throws Exception {
        Address address1 = new Address();
        address1.setLine1("123 Street");
        Address address2 = new Address();
        address2.setLine1("456 Street");

        when(addressService.getAddressesByUserId(1L)).thenReturn(Arrays.asList(address1, address2));

        mockMvc.perform(get("/users/1/addresses"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.size()").value(2));
    }

    @Test
    void testAddAddress() throws Exception {
        Address address = new Address();
        address.setLine1("123 Street");
        when(addressService.addAddress(eq(1L), any(Address.class))).thenReturn(address);

        mockMvc.perform(post("/users/1/addresses")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(address)))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.line1").value("123 Street"));
    }

    @Test
    void testGetAddressById() throws Exception {
        Address address = new Address();
        address.setLine1("123 Street");
        when(addressService.getAddress(1L)).thenReturn(Optional.of(address));

        mockMvc.perform(get("/addresses/1"))
               .andExpect(status().isOk())
               .andExpect(jsonPath("$.line1").value("123 Street"));
    }
}
