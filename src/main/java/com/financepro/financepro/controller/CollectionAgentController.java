package com.financepro.financepro.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.financepro.financepro.entity.CollectionAgent;
import com.financepro.financepro.service.CollectionAgentService;

@RestController
@RequestMapping("/agents")
public class CollectionAgentController {

    @Autowired
    private CollectionAgentService service;

    @PostMapping
    public CollectionAgent createAgent(
            @RequestBody CollectionAgent agent) {

        return service.createAgent(agent);
    }

    @GetMapping
    public List<CollectionAgent> getAllAgents() {

        return service.getAllAgents();
    }
}