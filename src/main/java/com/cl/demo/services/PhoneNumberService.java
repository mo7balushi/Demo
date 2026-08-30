package com.cl.demo.services;

import com.cl.demo.DemoApplication;
import com.cl.demo.entities.PhoneNumber;
import com.cl.demo.requestobjects.PhoneNumberCreateRequest;
import com.cl.demo.requestobjects.PhoneNumberUpdateRequest;
import com.cl.demo.utils.HelperUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class PhoneNumberService {


    public PhoneNumber addPhoneNumber(
            PhoneNumberCreateRequest request) {

        PhoneNumber phoneNumber = new PhoneNumber();

        phoneNumber.setId(UUID.randomUUID());

        phoneNumber.setIsActive(Boolean.TRUE);

        phoneNumber.setCreatedDate(new Date());

        phoneNumber.setCountryCode(
                request.getCountryCode()
        );

        phoneNumber.setPhoneNumber(
                request.getPhoneNumber()
        );

        DemoApplication.PhoneNumber_List.add(
                phoneNumber
        );

        return phoneNumber;
    }


    public PhoneNumber getPhoneNumberById(
            String uuid) {

        for (PhoneNumber phoneNumber :
                DemoApplication.PhoneNumber_List) {

            if (phoneNumber.getId() != null
                    && phoneNumber.getId()
                    .toString()
                    .equals(uuid)
                    && Boolean.TRUE.equals(
                    phoneNumber.getIsActive())) {

                return phoneNumber;
            }
        }

        return new PhoneNumber();
    }


    public List<PhoneNumber> getAllPhoneNumbers() {

        List<PhoneNumber> activePhoneNumbers =
                new ArrayList<>();

        for (PhoneNumber phoneNumber :
                DemoApplication.PhoneNumber_List) {

            if (Boolean.TRUE.equals(
                    phoneNumber.getIsActive())) {

                activePhoneNumbers.add(
                        phoneNumber
                );
            }
        }

        return activePhoneNumbers;
    }


    public PhoneNumber updatePhoneNumber(
            PhoneNumberUpdateRequest request) {

        PhoneNumber phoneNumber =
                getPhoneNumberById(
                        request.getUuid()
                );

        if (phoneNumber.getId() == null) {
            return phoneNumber;
        }


        phoneNumber.setCountryCode(
                HelperUtils.compare(
                        phoneNumber.getCountryCode(),
                        request.getCountryCodeToUpdate()
                )
        );


        if (request.getPhoneNumberToUpdate() != null) {

            phoneNumber.setPhoneNumber(
                    request.getPhoneNumberToUpdate()
            );
        }


        phoneNumber.setUpdatedDate(
                new Date()
        );


        return phoneNumber;
    }


    public Boolean deleteById(String uuid) {

        PhoneNumber phoneNumber =
                getPhoneNumberById(uuid);

        if (phoneNumber.getId() == null) {
            return false;
        }


        phoneNumber.setIsActive(
                Boolean.FALSE
        );


        phoneNumber.setUpdatedDate(
                new Date()
        );


        return true;
    }
}