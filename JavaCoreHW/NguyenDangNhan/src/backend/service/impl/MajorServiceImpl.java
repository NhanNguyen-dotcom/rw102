package backend.service.impl;

import backend.repository.IMajorRepository;
import backend.repository.impl.MajorRepositoryImpl;
import backend.service.IMajorService;
import entity.Major;

import java.util.List;

public class MajorServiceImpl implements IMajorService {
    private IMajorRepository repository;
    public MajorServiceImpl(){
        this.repository = new MajorRepositoryImpl();
    }
    @Override
    public List<Major> findAll() {
        return repository.findAll();
    }
}
