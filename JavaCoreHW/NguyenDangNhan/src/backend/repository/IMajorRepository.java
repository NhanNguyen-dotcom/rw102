package backend.repository;

import entity.Major;

import java.util.List;

public interface IMajorRepository {
    List<Major> findAll();
}
