package com.cl.demo.controllers;

import com.cl.demo.Requist.PersonCreateRequest;
import com.cl.demo.entities.Person;
import com.cl.demo.services.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/person")
public class PersonController {

    @Autowired
    public PersonService personService;


    // ADD PERSON
    @PostMapping("/add")
    public Map<String, String> addPerson(
            @RequestBody PersonCreateRequest request
    ) {

        return personService.addPerson(request);
    }


    // GET BY UUID
    @GetMapping("/getById")
    public Person getPersonById(
            @RequestParam String uuid
    ) {

        return personService.getPersonById(uuid);
    }


    // GET BY USERNAME
    @GetMapping("/getByUserName")
    public Person getPersonByUserName(
            @RequestParam String userName
    ) {

        return personService.getPersonByUserName(userName);
    }


    // GET ALL
    @GetMapping("/getAll")
    public List<Person> getAllPerson() {

        return personService.getAllPersons();
    }


    // UPDATE
    @PutMapping("/update")
    public Person updatePerson(
            @RequestParam String uuid,
            @RequestParam String nameToUpdate,
            @RequestParam String userNameToUpdate,
            @RequestParam String emailToUpdate
    ) {

        return personService.updatePerson(
                uuid,
                nameToUpdate,
                userNameToUpdate,
                emailToUpdate
        );
    }


    // GET USERNAME HISTORY
    @GetMapping("/userNameHistory")
    public List<String> getUserNameHistory(
            @RequestParam String uuid
    ) {

        return personService.getUserNameHistory(uuid);
    }


    // GET OLDEST USERNAME
    @GetMapping("/oldestUserName")
    public String getOldestUserName(
            @RequestParam String uuid
    ) {

        return personService.getOldestUserName(uuid);
    }


    // GET LATEST USERNAME
    @GetMapping("/latestUserName")
    public String getLatestUserName(
            @RequestParam String uuid
    ) {

        return personService.getLatestUserName(uuid);
    }
}