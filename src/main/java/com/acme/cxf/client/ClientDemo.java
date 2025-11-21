package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.net.URL;

public class ClientDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Client SOAP - Démonstration ===\n");

        // Configuration du service
        URL wsdl = new URL("http://localhost:8080/services/hello?wsdl");
        QName qname = new QName("http://api.cxf.acme.com/", "HelloService");
        Service svc = Service.create(wsdl, qname);
        HelloService port = svc.getPort(HelloService.class);

        // Test 1 : SayHello
        System.out.println("→ Test 1 : Appel de sayHello()");
        String greeting = port.sayHello("ClientJava");
        System.out.println("  Réponse : " + greeting);

        // Test 2 : FindPerson
        System.out.println("\n→ Test 2 : Appel de findPersonById()");
        Person person = port.findPersonById("P-777");
        System.out.println("  Person trouvée :");
        System.out.println("    - ID   : " + person.getId());
        System.out.println("    - Nom  : " + person.getName());
        System.out.println("    - Age  : " + person.getAge());

        System.out.println("\n✓ Tests terminés avec succès !");
    }
}

