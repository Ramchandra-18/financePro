package com.financepro.financepro.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.CollectionAgent;

public interface CollectionAgentRepository
        extends JpaRepository<CollectionAgent, Long> {

}