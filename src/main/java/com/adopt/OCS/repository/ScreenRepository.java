package com.adopt.OCS.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.adopt.OCS.entity.Screens;

@Repository
public interface ScreenRepository extends JpaRepository<Screens, Long> {
	
}
