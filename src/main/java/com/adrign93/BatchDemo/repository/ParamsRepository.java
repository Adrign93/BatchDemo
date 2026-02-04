package com.adrign93.BatchDemo.repository;

import com.adrign93.BatchDemo.domain.entity.BatchParams;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * The Params repository
 */
@Repository
public interface ParamsRepository extends JpaRepository<BatchParams, Long> {
}
