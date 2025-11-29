package com.eneskulpu.backend.repository;

import com.eneskulpu.backend.entities.SystemMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SystemMessageRepository extends JpaRepository<SystemMessage, Long> {


}
