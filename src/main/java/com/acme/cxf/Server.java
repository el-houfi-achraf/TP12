package com.acme.cxf;

import com.acme.cxf.impl.HelloServiceImpl;
import org.apache.cxf.jaxws.JaxWsServerFactoryBean;

/**
 * Serveur SOAP principal utilisant Apache CXF.
 * Ce serveur publie le service HelloService sur http://localhost:8080/services/hello
 *
 * Le WSDL est généré automatiquement et accessible à : http://localhost:8080/services/hello?wsdl
 *
 * Pour lancer :
 * 1. Vérifier que le port 8080 est libre
 * 2. Exécuter cette classe (Run 'Server.main()')
 * 3. Tester avec un navigateur, SoapUI, ou ClientDemo.java
 */
public class Server {
    public static void main(String[] args) {
        String address = "http://localhost:8080/services/hello";

        // Configuration du serveur CXF
        JaxWsServerFactoryBean factory = new JaxWsServerFactoryBean();
        factory.setServiceClass(HelloServiceImpl.class);
        factory.setAddress(address);

        // Publication du service
        factory.create();

        // Affichage des informations
        System.out.println("╔════════════════════════════════════════════════════════════╗");
        System.out.println("║    Service SOAP démarré avec succès !                     ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  WSDL : " + address + "?wsdl" + "      ║");
        System.out.println("║  Endpoint : " + address + "                     ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  Opérations disponibles :                                 ║");
        System.out.println("║    - SayHello(name: String) → String                      ║");
        System.out.println("║    - FindPerson(id: String) → Person                      ║");
        System.out.println("╠════════════════════════════════════════════════════════════╣");
        System.out.println("║  Le serveur est en écoute...                              ║");
        System.out.println("║  Appuyez sur Ctrl+C pour arrêter                          ║");
        System.out.println("╚════════════════════════════════════════════════════════════╝");
    }
}

