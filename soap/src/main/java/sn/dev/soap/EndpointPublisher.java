package sn.dev.soap;

import jakarta.xml.ws.Endpoint;
import sn.dev.soap.service.SchoolService;

public class EndpointPublisher {
    public static void main(String[] args) {
        Endpoint.publish("http://localhost:8080/ws/school", new SchoolService());
        System.out.println("Service SOAP lancé : http://localhost:8080/ws/school?wsdl");
    }
}
