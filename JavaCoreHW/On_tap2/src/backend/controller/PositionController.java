package backend.controller;

import backend.service.IDepartmentService;
import backend.service.IPositionService;
import backend.service.impl.DepartmentServiceImpl;
import backend.service.impl.PositionServiceImpl;
import entity.Department;
import entity.Position;

import java.util.List;

public class PositionController {
    private IPositionService service;

    public PositionController(){
        this.service = new PositionServiceImpl();
    }

    public List<Position> findAll(){
        return service.findAll();
    }
}
