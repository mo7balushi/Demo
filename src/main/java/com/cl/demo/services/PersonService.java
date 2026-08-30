package com.cl.demo.services;

import com.cl.demo.DemoApplication;
import com.cl.demo.Requist.PersonCreateRequest;
import com.cl.demo.entities.Person;
import com.cl.demo.entities.PhoneNumber;
import com.cl.demo.requestobjects.PhoneNumberCreateRequest;
import com.cl.demo.utils.HelperUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PersonService {

    public static final String PERSON_USERNAME_OR_EMAIL_ALREADY_TAKEN =
            "Given username or email is already taken";

    public static final String PERSON_SAVED =
            "Person saved";


    @Autowired
    private PhoneNumberService phoneNumberService;


    // =========================
    // ADD PERSON
    // =========================
    public Map<String, String> addPerson(
            PersonCreateRequest request) {

        Map<String, String> response =
                new HashMap<>();


        // Create Person
        Person person = new Person();

        person.setName(
                request.getPersonFirstName()
                        + " "
                        + request.getPersonMiddleName()
                        + " "
                        + request.getPersonLastName()
        );

        person.setUserName(
                request.getPersonUserName()
        );

        person.setEmail(
                request.getPersonEmail()
        );


        // =========================
        // CHECK USERNAME AND EMAIL
        // =========================

        if (DemoApplication.userNameMap.containsKey(
                person.getUserName())
                || DemoApplication.emails.contains(
                person.getEmail())) {

            response.put(
                    "response",
                    PERSON_USERNAME_OR_EMAIL_ALREADY_TAKEN
            );

            return response;
        }


        // =========================
        // PERSON AUTOMATIC DATA
        // =========================

        person.setId(
                UUID.randomUUID()
        );

        person.setIsActive(
                Boolean.TRUE
        );

        person.setCreatedDate(
                new Date()
        );


        // =========================
        // CREATE PHONE NUMBER
        // =========================

        PhoneNumberCreateRequest phoneRequest =
                new PhoneNumberCreateRequest();

        phoneRequest.setCountryCode(
                request.getPersonCountryCode()
        );

        phoneRequest.setPhoneNumber(
                request.getPersonPhoneNumber()
        );


        PhoneNumber phoneNumber =
                phoneNumberService.addPhoneNumber(
                        phoneRequest
                );


        // Connect PhoneNumber to Person
        person.setPhoneNumber(
                phoneNumber
        );


        // =========================
        // SAVE PERSON
        // =========================

        DemoApplication.Person_List.add(
                person
        );


        // Save email
        DemoApplication.emails.add(
                person.getEmail()
        );


        // Current username -> Person
        DemoApplication.userNameMap.put(
                person.getUserName(),
                person
        );


        // =========================
        // USERNAME HISTORY
        // =========================

        List<String> history =
                new ArrayList<>();

        history.add(
                person.getUserName()
        );

        DemoApplication.userNameHistory.put(
                person.getId(),
                history
        );


        response.put(
                "response",
                PERSON_SAVED
        );

        return response;
    }


    // =========================
    // GET PERSON BY ID
    // =========================
    public Person getPersonById(String uuid) {

        for (Person person :
                DemoApplication.Person_List) {

            if (person.getId() != null
                    && person.getId()
                    .toString()
                    .equals(uuid)
                    && Boolean.TRUE.equals(
                    person.getIsActive())) {

                return person;
            }
        }

        return new Person();
    }


    // =========================
    // GET PERSON BY USERNAME
    // =========================
    public Person getPersonByUserName(
            String userName) {

        Person person =
                DemoApplication.userNameMap.get(
                        userName
                );

        if (person != null
                && Boolean.TRUE.equals(
                person.getIsActive())) {

            return person;
        }

        return new Person();
    }


    // =========================
    // UPDATE PERSON
    // =========================
    public Person updatePerson(
            String uuid,
            String nameToUpdate,
            String userNameToUpdate,
            String emailToUpdate) {

        Person person =
                getPersonById(uuid);


        if (person.getId() == null) {
            return person;
        }


        String oldUserName =
                person.getUserName();

        String oldEmail =
                person.getEmail();


        String newName =
                HelperUtils.compare(
                        person.getName(),
                        nameToUpdate
                );


        String newUserName =
                HelperUtils.compare(
                        person.getUserName(),
                        userNameToUpdate
                );


        String newEmail =
                HelperUtils.compare(
                        person.getEmail(),
                        emailToUpdate
                );


        // =========================
        // CHECK USERNAME
        // =========================

        if (!oldUserName.equals(newUserName)) {

            if (DemoApplication.userNameMap
                    .containsKey(newUserName)) {

                return person;
            }
        }


        // =========================
        // CHECK EMAIL
        // =========================

        if (!oldEmail.equals(newEmail)) {

            if (DemoApplication.emails
                    .contains(newEmail)) {

                return person;
            }
        }


        // Update name
        person.setName(newName);


        // =========================
        // UPDATE USERNAME
        // =========================

        if (!oldUserName.equals(newUserName)) {

            DemoApplication.userNameMap.remove(
                    oldUserName
            );


            person.setUserName(
                    newUserName
            );


            DemoApplication.userNameMap.put(
                    newUserName,
                    person
            );


            List<String> history =
                    DemoApplication.userNameHistory.get(
                            person.getId()
                    );


            if (history == null) {

                history = new ArrayList<>();

                history.add(oldUserName);

                DemoApplication.userNameHistory.put(
                        person.getId(),
                        history
                );
            }


            history.add(
                    newUserName
            );
        }


        // =========================
        // UPDATE EMAIL
        // =========================

        if (!oldEmail.equals(newEmail)) {

            DemoApplication.emails.remove(
                    oldEmail
            );

            person.setEmail(
                    newEmail
            );

            DemoApplication.emails.add(
                    newEmail
            );
        }


        // =========================
        // UPDATE DATE
        // =========================

        person.setUpdatedDate(
                new Date()
        );


        return person;
    }


    // =========================
    // GET ALL PERSONS
    // =========================
    public List<Person> getAllPersons() {

        List<Person> activePersons =
                new ArrayList<>();

        for (Person person :
                DemoApplication.Person_List) {

            if (Boolean.TRUE.equals(
                    person.getIsActive())) {

                activePersons.add(person);
            }
        }

        return activePersons;
    }


    // =========================
    // USERNAME HISTORY
    // =========================
    public List<String> getUserNameHistory(
            String uuid) {

        Person person =
                getPersonById(uuid);

        if (person.getId() == null) {
            return new ArrayList<>();
        }

        List<String> history =
                DemoApplication.userNameHistory.get(
                        person.getId()
                );

        if (history == null) {
            return new ArrayList<>();
        }

        return history;
    }


    // =========================
    // OLDEST USERNAME
    // =========================
    public String getOldestUserName(
            String uuid) {

        List<String> history =
                getUserNameHistory(uuid);

        if (history.isEmpty()) {
            return "No username found";
        }

        return history.get(0);
    }


    // =========================
    // LATEST USERNAME
    // =========================
    public String getLatestUserName(
            String uuid) {

        List<String> history =
                getUserNameHistory(uuid);

        if (history.isEmpty()) {
            return "No username found";
        }

        return history.get(
                history.size() - 1
        );
    }
}