package backend.controller;

import backend.service.IMajorService;
import backend.service.impl.MajorServiceImpl;
import entity.Major;

import java.util.List;

public class MajorController {
    private IMajorService service;
    public MajorController(){
        this.service = new MajorServiceImpl();
    }
    public List<Major> findAll() {
        return service.findAll();
    }
}
