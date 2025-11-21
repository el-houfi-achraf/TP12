package com.acme.cxf.api;

import com.acme.cxf.model.Person;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;

/**
 * Interface du contrat JAX-WS du service SOAP.
 * Les annotations définissent la structure du WSDL généré automatiquement.
 */
@WebService(targetNamespace = "http://api.cxf.acme.com/")
public interface HelloService {

    /**
     * Opération de salutation simple.
     * @param name Le nom de la personne à saluer
     * @return Un message de salutation
     */
    @WebMethod(operationName = "SayHello")
    @WebResult(name = "greeting")
    String sayHello(@WebParam(name = "name") String name);

    /**
     * Recherche d'une personne par ID.
     * @param id L'identifiant de la personne
     * @return L'objet Person correspondant
     */
    @WebMethod(operationName = "FindPerson")
    @WebResult(name = "person")
    Person findPersonById(@WebParam(name = "id") String id);
}

