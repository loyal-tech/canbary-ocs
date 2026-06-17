package com.adopt.OCS.repository;

import com.adopt.OCS.entity.CustReplyItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustReplyItemRepository extends JpaRepository<CustReplyItem, Integer> {
}
