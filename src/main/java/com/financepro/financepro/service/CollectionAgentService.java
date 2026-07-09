package com.financepro.financepro.service;

import java.util.List;

import com.financepro.financepro.entity.CollectionAgent;

public interface CollectionAgentService {

    CollectionAgent createAgent(
            CollectionAgent agent);

    List<CollectionAgent> getAllAgents();
}