package com.acme.cxf.security;

import org.apache.wss4j.common.ext.WSPasswordCallback;
import javax.security.auth.callback.*;
import java.io.IOException;
import java.util.Map;

/**
 * Callback Handler pour valider les UsernameToken WS-Security.
 * Vérifie le mot de passe fourni dans le header SOAP contre une map d'utilisateurs.
 */
public class UTPasswordCallback implements CallbackHandler {

    private final Map<String, String> users;

    public UTPasswordCallback(Map<String, String> users) {
        this.users = users;
    }

    @Override
    public void handle(Callback[] callbacks) throws IOException, UnsupportedCallbackException {
        for (Callback cb : callbacks) {
            if (cb instanceof WSPasswordCallback) {
                WSPasswordCallback pc = (WSPasswordCallback) cb;
                String username = pc.getIdentifier();
                String password = users.get(username);

                if (password != null) {
                    pc.setPassword(password);
                } else {
                    throw new IOException("Utilisateur inconnu : " + username);
                }
            }
        }
    }
}

