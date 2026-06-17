package com.adopt.OCS.mvno.Repository;

import com.adopt.OCS.mvno.Entity.Mvno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


@Repository
public interface MvnoRepository extends JpaRepository<Mvno,Long> {

    @Query("select t.name from Mvno t where t.id=:id")
    String findMvnoNameById(Long id);

}
