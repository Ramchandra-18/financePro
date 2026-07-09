package com.financepro.financepro.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.financepro.financepro.entity.CollectionAgent;
import com.financepro.financepro.repository.CollectionAgentRepository;
import com.financepro.financepro.service.CollectionAgentService;

@Service
public class CollectionAgentServiceImpl
        implements CollectionAgentService {

    @Autowired
    private CollectionAgentRepository repository;

    @Override
    public CollectionAgent createAgent(
            CollectionAgent agent) {

        return repository.save(agent);
    }

    @Override
    public List<CollectionAgent> getAllAgents() {

        return repository.findAll();
    }
}