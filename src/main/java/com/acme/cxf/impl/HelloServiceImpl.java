package com.acme.cxf.impl;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;
import javax.jws.WebService;

/**
 * Implémentation du service SOAP HelloService.
 * Les données sont simulées (en production, elles viendraient d'une base de données).
 */
@WebService(
    serviceName = "HelloService",
    portName = "HelloServicePort",
    endpointInterface = "com.acme.cxf.api.HelloService",
    targetNamespace = "http://api.cxf.acme.com/"
)
public class HelloServiceImpl implements HelloService {

    @Override
    public String sayHello(String name) {
        if (name == null || name.trim().isEmpty()) {
            return "Bonjour, inconnu !";
        }
        return "Bonjour, " + name + " !";
    }

    @Override
    public Person findPersonById(String id) {
        // Simulation de données (normalement issues d'une base de données)
        return new Person(id, "Ada Lovelace", 36);
    }
}

