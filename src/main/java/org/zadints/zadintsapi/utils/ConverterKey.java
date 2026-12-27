package org.zadints.zadintsapi.utils;

import org.springframework.core.io.Resource;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.PKCS8EncodedKeySpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

public class ConverterKey<T> {

    public T convert(Resource resource, Class<T> type) throws Exception {

        String pem = new String(
                resource.getInputStream().readAllBytes(),
                StandardCharsets.UTF_8
        );

        KeyFactory keyFactory = KeyFactory.getInstance("RSA");

        Object result;

        if (type == RSAPrivateKey.class) {

            String content = pem
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replace("-----BEGIN PUBLIC KEY-----", "")
                    .replace("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s", "");

            byte[] decoded = Base64.getDecoder().decode(content);

            System.out.println("Recurso: " + resource.getDescription());
            System.out.println("Tipo: " + type.getName());
            System.out.println("Tamaño de clave: " + decoded.length);
            System.out.printf("Primeros bytes: %02X %02X %02X %02X%n",
                    decoded[0], decoded[1], decoded[2], decoded[3]);

            PKCS8EncodedKeySpec spec = new PKCS8EncodedKeySpec(decoded);

            result = keyFactory.generatePrivate(spec);

        } else if (type == RSAPublicKey.class) {

            String content = pem
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replace("-----BEGIN PUBLIC KEY-----", "")
                    .replace("-----END PUBLIC KEY-----", "")
                    .replaceAll("\\s", "");

            byte[] decoded = Base64.getDecoder().decode(content);

            System.out.println("Recurso: " + resource.getDescription());
            System.out.println("Tipo: " + type.getName());
            System.out.println("Tamaño de clave: " + decoded.length);
            System.out.printf("Primeros bytes: %02X %02X %02X %02X%n",
                    decoded[0], decoded[1], decoded[2], decoded[3]);

            X509EncodedKeySpec spec = new X509EncodedKeySpec(decoded);

            result = keyFactory.generatePublic(spec);

        } else {
            throw new KeyException("No valid RSA key type");
        }

        return type.cast(result);
    }
}
