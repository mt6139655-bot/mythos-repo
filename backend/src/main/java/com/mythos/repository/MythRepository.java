package com.mythos.repository;

import com.mythos.model.Myth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface MythRepository extends
        JpaRepository<Myth, Long>,
        JpaSpecificationExecutor<Myth> {
}
