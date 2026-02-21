package com.example.demointellijidespringboothelloworld;

import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SoftwareEngineerService {
    private final SoftwareEngineerRepository softwareEngineerRepository;


    public SoftwareEngineerService(SoftwareEngineerRepository softwareEngineerRepository) {
        this.softwareEngineerRepository = softwareEngineerRepository;
    }


    public List<SoftwareEngineer> getSoftwareEngineers() {
        return this.softwareEngineerRepository.findAll();
    }

    public SoftwareEngineer create(SoftwareEngineer softwareEngineer) {
        return this.softwareEngineerRepository.save(softwareEngineer);
    }

    public SoftwareEngineer findOne(Integer id) {
        return softwareEngineerRepository.findById(id).orElseThrow(
                () -> new IllegalStateException("not found the id: " + id)
        );
    }
}
