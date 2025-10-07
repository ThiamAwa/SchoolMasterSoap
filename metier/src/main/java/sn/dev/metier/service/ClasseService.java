package sn.dev.metier.service;

import sn.dev.metier.entity.ClasseEntity;
import sn.dev.metier.entity.SectorEntity;

import java.util.ArrayList;
import java.util.List;

public class ClasseService {
    private final List<ClasseEntity> classes = new ArrayList<>();

    public List<ClasseEntity> getAllClasses() {
        return classes;
    }

    public void addClasse(ClasseEntity classe) {
        classes.add(classe);
    }
}
