package backend.controller;

import backend.service.IStudentService;
import backend.service.impl.StudentServiceImpl;
import entity.Student;

import java.util.List;

public class StudentController {
    private IStudentService service;

    public StudentController(){
        this.service = new StudentServiceImpl();
    }

    public List<Student> findAll(){
        return service.findAll();
    }

    public boolean create(Student student){
        return service.create(student);
    }

    public boolean update(int id, int majorId, String majorName){
        return service.update(id, majorId, majorName);
    }

    public boolean delete(int id){
        return service.delete(id);
    }

    public List<Student> findByMajor(String majorName){
        return service.findByMajor(majorName);
    }

    public boolean checkPassword(String password){
        return service.checkPassword(password);
    }

    public boolean checkEmailExists(String email, Integer id){
        return service.checkEmailExists(email, id);
    }

    public boolean checkIdExists(int id){
        return service.checkIdExists(id);
    }
}
