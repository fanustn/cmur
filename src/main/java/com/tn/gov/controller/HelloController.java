package com.tn.gov.controller;
//import org.springframework.web.bind.annotation.*;

//import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;
//import com.tn.gov.repository.databaseRepositoryTester;
import com.tn.gov.controller.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;
import com.tn.gov.entity.cm.CMIndividualEntity;
import com.tn.gov.repository.*;


@RestController
@RequestMapping()
public class HelloController {

	private static final Logger log = LoggerFactory.getLogger(HelloController.class);

	@Autowired
	private TestingRepository testingRepository;
	@Autowired
	private TestingRepoCmIndividual testingRepoCmIndividual;

	@GetMapping("/hello")
	public String sayHello() {
		log.info("inside hello getmapping");
		return "welcome Here to java working backend";
	}

	@GetMapping("/working")
	public String sayWorking() {
		log.info("inside hello getmapping");
		return "It is working ";
	}

	@PostMapping("/hello")
	public String sayBye() {
		return "Received your welcome message";
	}

	@GetMapping("/databasetest/cmadditionaldetails")
	public List<CMAdditionalDetailsEntity> testDBConnection() {
		log.info("inside database test controller");
		log.info(testingRepository.findAll().toString());
		return testingRepository.findAll();
	}

	@GetMapping("/working/test")
	public List<CMIndividualEntity> testsingledataCMIndividualEntity() {
		log.info("inside database test controller");
		return testingRepoCmIndividual.findAll();
	}

}