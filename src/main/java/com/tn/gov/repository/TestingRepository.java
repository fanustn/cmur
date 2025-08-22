package com.tn.gov.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tn.gov.entity.cm.CMAdditionalDetailsEntity;

@Repository
public interface TestingRepository extends JpaRepository<CMAdditionalDetailsEntity, Long>{
	
}