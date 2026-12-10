package backend.repository;

import entity.Student;

import java.util.List;

public interface IStudentRepository {
    List<Student> findAll();
    boolean create(Student student);
    boolean update(int id, int majorId, String majorName);
    boolean delete(int id);
    List<Student> findByMajor(String majorName);
    boolean checkPassword(String password);
    boolean checkEmailExists(String email, Integer id);
    boolean checkIdExists(int id);
}
