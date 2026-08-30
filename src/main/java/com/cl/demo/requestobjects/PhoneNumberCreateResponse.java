package com.cl.demo.responseobjects;

import com.cl.demo.entities.PhoneNumber;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class PhoneNumberCreateResponse {

    private String phoneNumberId;

    private String countryCode;

    private Long phoneNumber;


    public static PhoneNumberCreateResponse convert(
            PhoneNumber phoneNumber) {

        PhoneNumberCreateResponse response =
                new PhoneNumberCreateResponse();

        if (phoneNumber.getId() != null) {
            response.setPhoneNumberId(
                    phoneNumber.getId().toString()
            );
        }

        response.setCountryCode(
                phoneNumber.getCountryCode()
        );

        response.setPhoneNumber(
                phoneNumber.getPhoneNumber()
        );

        return response;
    }


    public static List<PhoneNumberCreateResponse> convert(
            List<PhoneNumber> phoneNumbers) {

        List<PhoneNumberCreateResponse> responses =
                new ArrayList<>();

        for (PhoneNumber phoneNumber : phoneNumbers) {

            responses.add(
                    convert(phoneNumber)
            );
        }

        return responses;
    }
}