package com.cl.demo.controllers;

import com.cl.demo.entities.PhoneNumber;
import com.cl.demo.requestobjects.PhoneNumberCreateRequest;
import com.cl.demo.requestobjects.PhoneNumberUpdateRequest;
import com.cl.demo.responseobjects.PhoneNumberCreateResponse;
import com.cl.demo.responseobjects.PhoneNumberUpdateResponse;
import com.cl.demo.services.PhoneNumberService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("phoneNumber")
public class PhoneNumberController {

    @Autowired
    public PhoneNumberService phoneNumberService;


    // ADD
    @PostMapping("add")
    public PhoneNumberCreateResponse addPhoneNumber(
            @RequestBody PhoneNumberCreateRequest request) {

        PhoneNumber phoneNumber =
                phoneNumberService.addPhoneNumber(request);

        return PhoneNumberCreateResponse.convert(phoneNumber);
    }


    // GET BY ID
    @GetMapping("getById")
    public PhoneNumberCreateResponse getPhoneNumberById(
            @RequestParam String uuid) {

        PhoneNumber phoneNumber =
                phoneNumberService.getPhoneNumberById(uuid);

        return PhoneNumberCreateResponse.convert(phoneNumber);
    }


    // GET ALL
    @GetMapping("getAll")
    public List<PhoneNumberCreateResponse> getAllPhoneNumbers() {

        List<PhoneNumber> phoneNumbers =
                phoneNumberService.getAllPhoneNumbers();

        return PhoneNumberCreateResponse.convert(phoneNumbers);
    }


    // UPDATE
    @PutMapping("update")
    public PhoneNumberUpdateResponse updatePhoneNumber(
            @RequestBody PhoneNumberUpdateRequest request) {

        PhoneNumber phoneNumber =
                phoneNumberService.updatePhoneNumber(request);

        return PhoneNumberUpdateResponse.convert(phoneNumber);
    }


    // DELETE
    @DeleteMapping("deleteById")
    public Boolean deleteById(
            @RequestParam String uuid) {

        return phoneNumberService.deleteById(uuid);
    }
}