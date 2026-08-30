package com.cl.demo;

import com.cl.demo.entities.Person;
import com.cl.demo.entities.PhoneNumber;
import com.cl.demo.entities.Task;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.*;

@SpringBootApplication
public class DemoApplication {

	public static List<Person> Person_List =
			new ArrayList<>();

	public static List<Task> Task_List =
			new ArrayList<>();

	public static List<PhoneNumber> PhoneNumber_List =
			new ArrayList<>();


	// Email must be unique
	public static Set<String> emails =
			new HashSet<>();


	// Current username -> Person
	public static Map<String, Person> userNameMap =
			new HashMap<>();


	// Person UUID -> All usernames used by this person
	public static Map<UUID, List<String>> userNameHistory =
			new HashMap<>();


	public static void main(String[] args) {

		SpringApplication.run(
				DemoApplication.class,
				args
		);
	}
}