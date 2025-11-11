package server;

import jakarta.xml.ws.Endpoint;
import service.Calculatrice;

public class ServeurJWS {
    public static void main(String[] args) {
        String url = "http://localhost:8080/calculatrice";
        System.out.println("Démarrage du service SOAP à : " + url + "?wsdl");
        Endpoint.publish(url, new Calculatrice());
        System.out.println("Service prêt !");
    }
}