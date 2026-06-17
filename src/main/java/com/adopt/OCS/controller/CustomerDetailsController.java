package com.adopt.OCS.controller;

import com.adopt.OCS.dto.CustomerDetailsDto;
import com.adopt.OCS.services.CustomerDetailsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/AdoptOcsEngine")
public class CustomerDetailsController {

    @Autowired
    CustomerDetailsService customerDetailsService;

    @GetMapping("/GetCustomerDetails/{username}/{mvnoId}")
    public CustomerDetailsDto GetCustomerDetails(@PathVariable String username, @PathVariable("mvnoId") Integer mvnoId) {
        CustomerDetailsDto customerDetailsDto = new CustomerDetailsDto();
        try {
            customerDetailsDto = customerDetailsService.GetCustomerDetails(username , mvnoId);
            return customerDetailsDto;
        } catch (Exception e) {
            log.info("GetCustomerDetails With Response Message:{}");
            e.printStackTrace();
        }
        return customerDetailsDto;
    }

}
