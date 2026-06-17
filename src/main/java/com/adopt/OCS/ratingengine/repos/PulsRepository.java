package com.adopt.OCS.ratingengine.repos;

import com.adopt.OCS.ratingengine.model.PulseManagement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PulsRepository  extends JpaRepository<PulseManagement, Long> {
}
