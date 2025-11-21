package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import com.acme.cxf.security.UTPasswordCallback;
import org.apache.cxf.endpoint.Server;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;
import org.apache.cxf.ws.security.wss4j.WSS4JInInterceptor;
import java.util.HashMap;
import java.util.Map;

/**
 * Serveur SOAP sécurisé avec WS-Security (UsernameToken).
 * Les clients doivent fournir un UsernameToken valide dans le header SOAP.
 */
public class SecureServer {
    public static void main(String[] args) {
        // Configuration WS-Security : UsernameToken en PasswordText
        Map<String, Object> inProps = new HashMap<>();
        inProps.put("action", "UsernameToken");
        inProps.put("passwordType", "PasswordText");

        // Base d'utilisateurs (en production : utiliser une base de données)
        Map<String, String> users = Map.of(
            "student", "secret123",
            "admin", "admin123"
        );
        inProps.put("passwordCallbackRef", new UTPasswordCallback(users));

        // Création de l'intercepteur WS-Security
        WSS4JInInterceptor wssIn = new WSS4JInInterceptor(inProps);

        // Configuration du serveur CXF
        String address = "http://localhost:8080/services/hello-secure";
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setAddress(address);

        Server server = factory.create();
        server.getEndpoint().getInInterceptors().add(wssIn);

        System.out.println("✓ Service SOAP sécurisé démarré avec succès !");
        System.out.println("✓ WSDL disponible à : " + address + "?wsdl");
        System.out.println("✓ Endpoint sécurisé : " + address);
        System.out.println("\n→ Authentification requise (UsernameToken) :");
        System.out.println("  - Utilisateur : student / Mot de passe : secret123");
        System.out.println("  - Utilisateur : admin   / Mot de passe : admin123");
        System.out.println("\n→ Le serveur est en écoute... (Ctrl+C pour arrêter)");
    }
}

