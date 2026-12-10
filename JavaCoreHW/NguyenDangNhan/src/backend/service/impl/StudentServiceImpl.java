package backend.service.impl;

import backend.repository.IStudentRepository;
import backend.repository.impl.StudentRepositoryImpl;
import backend.service.IStudentService;
import entity.Student;

import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private IStudentRepository repository;

    public StudentServiceImpl(){
        this.repository = new StudentRepositoryImpl();
    }

    @Override
    public List<Student> findAll() {
        return repository.findAll();
    }

    @Override
    public boolean create(Student student) {
        return repository.create(student);
    }

    @Override
    public boolean update(int id, int majorId, String majorName) {
        return repository.update(id, majorId, majorName);
    }

    @Override
    public boolean delete(int id) {
        return repository.delete(id);
    }

    @Override
    public List<Student> findByMajor(String majorName) {
        return repository.findByMajor(majorName);
    }

    @Override
    public boolean checkPassword(String password) {
        return repository.checkPassword(password);
    }

    @Override
    public boolean checkEmailExists(String email, Integer id) {
        return repository.checkEmailExists(email, id);
    }

    @Override
    public boolean checkIdExists(int id) {
        return repository.checkIdExists(id);
    }
}
