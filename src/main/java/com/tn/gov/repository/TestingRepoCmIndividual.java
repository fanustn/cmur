package com.tn.gov.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.tn.gov.entity.cm.CMIndividualEntity;


@Repository
public interface TestingRepoCmIndividual extends JpaRepository<CMIndividualEntity, Long>{
	
}