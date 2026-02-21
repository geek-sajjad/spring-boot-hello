package com.example.demointellijidespringboothelloworld;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/software-engineers")
public class SoftwareEngineerController {
    private final SoftwareEngineerService softwareEngineerService;

    public SoftwareEngineerController(SoftwareEngineerService softwareEngineerService) {
        this.softwareEngineerService = softwareEngineerService;
    }

    @GetMapping
    public List<SoftwareEngineer>  getEngineers() {
//        return List.of(
//                new SoftwareEngineer(
//                        1,
//                        "sajad",
//                        "node.js, Nest.js, postgres"
//                ),
//                new SoftwareEngineer(
//                        2,
//                        "ali",
//                        "react, javascript"
//                )
//        );

        return softwareEngineerService.getSoftwareEngineers();
    }

    @GetMapping("{id}")
    public SoftwareEngineer getOne(@PathVariable Integer id) {
        return softwareEngineerService.findOne(id);
    }

    @PostMapping
    public SoftwareEngineer create(@RequestBody SoftwareEngineer sf) {
        return softwareEngineerService.create(sf);
    }
}
