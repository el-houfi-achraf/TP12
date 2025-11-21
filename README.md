# Projet SOAP avec Apache CXF - Lab Complet

<img width="1896" height="1068" alt="image" src="https://github.com/user-attachments/assets/148ffce2-c325-4dbb-bcbf-1c253964b3c7" />

<img width="1892" height="990" alt="image" src="https://github.com/user-attachments/assets/4d0ef3e3-8748-43f8-84c9-9577c3237919" />

## 📋 Description
Ce projet illustre la création d'un service SOAP avec Apache CXF, incluant :
- Service SOAP JAX-WS code-first
- Sérialisation JAXB
- Génération automatique du WSDL
- Client Java
- Sécurité WS-Security (UsernameToken)

## 🎯 Objectifs d'apprentissage
- ✅ Structurer un service SOAP JAX-WS avec Apache CXF
- ✅ Comprendre et exploiter le WSDL
- ✅ Sérialiser des objets Java en XML avec JAXB
- ✅ Consommer le service via client Java et SoapUI
- ✅ Sécuriser avec WS-Security (UsernameToken)

## 📦 Pré-requis
- Java 17+
- Maven 3.8+
- SoapUI (optionnel)
- Port 8080 libre

## 🏗️ Architecture du projet

```
soap-cxf-service/
├── src/main/java/com/acme/cxf/
│   ├── api/
│   │   └── HelloService.java          # Interface du contrat SOAP
│   ├── impl/
│   │   └── HelloServiceImpl.java      # Implémentation du service
│   ├── model/
│   │   └── Person.java                # Modèle JAXB
│   ├── security/
│   │   └── UTPasswordCallback.java    # Validation UsernameToken
│   ├── client/
│   │   ├── ClientDemo.java            # Client non sécurisé
│   │   └── SecureClientDemo.java      # Client sécurisé
│   ├── Server.java                    # Serveur non sécurisé
│   └── SecureServer.java              # Serveur sécurisé
└── pom.xml
```

## 🚀 Étapes d'exécution

### Étape 1 : Compilation du projet
```bash
mvn clean package -DskipTests
```

### Étape 2 : Lancer le serveur non sécurisé
```bash
mvn exec:java -Dexec.mainClass="com.acme.cxf.Server"
```

**Endpoints disponibles :**
- Service : http://localhost:8080/services/hello
- WSDL : http://localhost:8080/services/hello?wsdl

### Étape 3 : Tester avec le client Java
Dans un autre terminal :
```bash
mvn exec:java -Dexec.mainClass="com.acme.cxf.client.ClientDemo"
```

### Étape 4 : Lancer le serveur sécurisé
```bash
mvn exec:java -Dexec.mainClass="com.acme.cxf.SecureServer"
```

**Endpoints disponibles :**
- Service sécurisé : http://localhost:8080/services/hello-secure
- WSDL : http://localhost:8080/services/hello-secure?wsdl

**Utilisateurs autorisés :**
- `student` / `secret123`
- `admin` / `admin123`

### Étape 5 : Tester avec le client sécurisé
```bash
mvn exec:java -Dexec.mainClass="com.acme.cxf.client.SecureClientDemo"
```

## 🧪 Tests avec SoapUI

### 1. Importer le WSDL
- Créer un nouveau projet SOAP
- URL : `http://localhost:8080/services/hello?wsdl` (ou hello-secure)

### 2. Tester SayHello
**Requête :**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:api="http://api.cxf.acme.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <api:SayHello>
         <name>Lachgar</name>
      </api:SayHello>
   </soapenv:Body>
</soapenv:Envelope>
```

### 3. Tester FindPerson
**Requête :**
```xml
<soapenv:Envelope xmlns:soapenv="http://schemas.xmlsoap.org/soap/envelope/" 
                  xmlns:api="http://api.cxf.acme.com/">
   <soapenv:Header/>
   <soapenv:Body>
      <api:FindPerson>
         <id>P-001</id>
      </api:FindPerson>
   </soapenv:Body>
</soapenv:Envelope>
```

### 4. Configurer WS-Security dans SoapUI
Pour l'endpoint sécurisé :
1. Clic droit sur la requête → **Add WSS → Username**
2. Configuration :
   - Username : `student`
   - Password : `secret123`
   - Password Type : `PasswordText`

## 📖 Concepts clés

### WSDL (Web Services Description Language)
Le WSDL décrit le contrat du service :
- **types** : définitions XSD (ex. Person)
- **messages** : requêtes/réponses
- **portType** : interface logique et opérations
- **binding** : protocole (SOAP/HTTP)
- **service** : endpoint réel (URL)

### JAXB (Java Architecture for XML Binding)
Convertit automatiquement :
- Java → XML (Marshal)
- XML → Java (Unmarshal)

Annotations utilisées :
- `@XmlRootElement` : élément racine
- `@XmlElement` : propriété sérialisable

### WS-Security
Sécurité au niveau message SOAP :
- **UsernameToken** : authentification par login/password
- **PasswordText** : mot de passe en clair (nécessite HTTPS)
- **PasswordDigest** : mot de passe haché (recommandé)

## 🔒 Bonnes pratiques de sécurité

1. **HTTPS obligatoire** avec UsernameToken PasswordText
2. Préférer **PasswordDigest** en production
3. Ajouter **signature** et **chiffrement** pour données sensibles
4. Utiliser un **keystore** pour les certificats
5. Externaliser les credentials (base de données, vault)

## 🛠️ Dépannage

### WSDL introuvable
Vérifier que le serveur est démarré et que le port 8080 est libre.

### Erreur jakarta.* manquantes
Vérifier les versions dans pom.xml :
- CXF 4.x → Jakarta EE
- CXF 3.x → javax.*

### UsernameToken rejeté
Vérifier :
- Le passwordType (Text vs Digest)
- Les credentials (student/secret123)
- La configuration WS-Security

### Port 8080 occupé
Modifier le port dans Server.java et SecureServer.java :
```java
String address = "http://localhost:9090/services/hello";
```

## 📚 Pour aller plus loin

### Extension Spring Boot
Intégrer avec `cxf-spring-boot-starter-jaxws` :
```xml
<dependency>
    <groupId>org.apache.cxf</groupId>
    <artifactId>cxf-spring-boot-starter-jaxws</artifactId>
    <version>4.0.3</version>
</dependency>
```

### WS-Policy
Déclarer la sécurité directement dans le WSDL avec WS-Policy.

### Contract-First
Partir d'un WSDL existant et générer le code avec wsdl2java :
```xml
<plugin>
    <groupId>org.apache.cxf</groupId>
    <artifactId>cxf-codegen-plugin</artifactId>
    <version>4.0.3</version>
    <executions>
        <execution>
            <goals>
                <goal>wsdl2java</goal>
            </goals>
            <configuration>
                <wsdlOptions>
                    <wsdlOption>
                        <wsdl>src/main/resources/service.wsdl</wsdl>
                    </wsdlOption>
                </wsdlOptions>
            </configuration>
        </execution>
    </executions>
</plugin>
```

### Tests automatisés
Créer des tests JUnit avec un serveur CXF embarqué.

## 📄 Licence
Ce projet est à but pédagogique.

## 👤 Auteur
Lab SOAP avec Apache CXF - Formation SOA

