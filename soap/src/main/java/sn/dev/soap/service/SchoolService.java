package sn.dev.soap.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import sn.dev.metier.entity.ClasseEntity;
import sn.dev.metier.service.ClasseService;

import java.util.List;

@WebService
public class SchoolService {
    private final ClasseService classeService = new ClasseService();

    @WebMethod
    public void addClasse(Long id, String name, String description) {
        ClasseEntity classe = new ClasseEntity(id, name, description, null);
        classeService.addClasse(classe);
    }

    @WebMethod
    public List<ClasseEntity> getAllClasses() {
        return classeService.getAllClasses();
    }
}
