package com.acme.cxf.client;

import com.acme.cxf.api.HelloService;
import com.acme.cxf.model.Person;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.ws.security.wss4j.WSS4JOutInterceptor;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

/**
 * Client pour le service SOAP sécurisé.
 * Ajoute automatiquement le UsernameToken dans le header SOAP.
 */
public class SecureClientDemo {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Client SOAP Sécurisé - Démonstration ===\n");

        // Configuration du service
        URL wsdl = new URL("http://localhost:8080/services/hello-secure?wsdl");
        QName qname = new QName("http://api.cxf.acme.com/", "HelloService");
        Service svc = Service.create(wsdl, qname);
        HelloService port = svc.getPort(HelloService.class);

        // Configuration WS-Security côté client
        Client client = ClientProxy.getClient(port);

        Map<String, Object> outProps = new HashMap<>();
        outProps.put("action", "UsernameToken");
        outProps.put("user", "student");
        outProps.put("passwordType", "PasswordText");
        outProps.put("password", "secret123");

        WSS4JOutInterceptor wssOut = new WSS4JOutInterceptor(outProps);
        client.getOutInterceptors().add(wssOut);

        System.out.println("→ Connexion avec : student / secret123\n");

        // Test 1 : SayHello
        System.out.println("→ Test 1 : Appel de sayHello()");
        String greeting = port.sayHello("SecureClient");
        System.out.println("  Réponse : " + greeting);

        // Test 2 : FindPerson
        System.out.println("\n→ Test 2 : Appel de findPersonById()");
        Person person = port.findPersonById("P-999");
        System.out.println("  Person trouvée :");
        System.out.println("    - ID   : " + person.getId());
        System.out.println("    - Nom  : " + person.getName());
        System.out.println("    - Age  : " + person.getAge());

        System.out.println("\n✓ Tests sécurisés terminés avec succès !");
    }
}

