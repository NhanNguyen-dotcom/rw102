package backend.service;

import entity.Department;
import entity.Position;

import java.util.List;

public interface IPositionService {
    List<Position> findAll();
}
