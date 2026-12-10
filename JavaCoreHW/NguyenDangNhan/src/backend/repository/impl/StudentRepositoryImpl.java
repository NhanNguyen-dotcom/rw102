package backend.repository.impl;

import backend.controller.StudentController;
import backend.repository.IStudentRepository;
import entity.Major;
import entity.Student;
import utils.JDBCUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.*;

public class StudentRepositoryImpl implements IStudentRepository {
    @Override
    public List<Student> findAll() {
        Connection connection = null;
        List<Student> students = new ArrayList<>();
        try {
            connection = JDBCUtils.getConnection();
            String sql = "select st.*, ma.major_name\n" +
                    "from Student st\n" +
                    "left join Major ma on st.major_id = ma.major_id";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()){
                int id = resultSet.getInt("student_id");
                String fullName = resultSet.getString("full_name");
                String email = resultSet.getString("email");
                LocalDate date = resultSet.getDate("date_of_birth").toLocalDate();

                Major major = null;
                if(Objects.nonNull(resultSet.getString("major_id"))){
                    int majorId = resultSet.getInt("major_id");
                    String majorName = resultSet.getString("major_name");
                    major = new Major(majorId, majorName);
                }
                Student student = new Student(id, fullName, email, date, major);
                students.add(student);
            }
        } catch (Exception e){
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return students;
    }

    @Override
    public boolean create(Student student) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "INSERT INTO Student (`full_name`, `email`, `date_of_birth`, `major_id`)\n" +
                    "VALUES (?, ?, ?, ?);";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, student.getFullName());
            statement.setString(2, student.getEmail());
            statement.setDate(3, java.sql.Date.valueOf(student.getDate()));
            statement.setInt(4, student.getMajor().getMajorId());

            int c = statement.executeUpdate();
            return c > 0;
        } catch (Exception e){
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public boolean update(int id, int majorId, String majorName) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "update Student set major_id = ? where student_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, majorId);
            statement.setInt(2, id);

            int c = statement.executeUpdate();
            return c > 0;

        } catch (Exception e){
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public boolean delete(int id) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "delete from Student where student_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);

            int c = statement.executeUpdate();
            return c > 0;
        } catch (Exception e){
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public List<Student> findByMajor(String majorName) {
        Connection connection = null;
        List<Student> students = new ArrayList<>();

        try {
            connection = JDBCUtils.getConnection();

            String sql = "SELECT st.*, ma.major_name " +
                    "FROM Student st " +
                    "JOIN Major ma ON st.major_id = ma.major_id " +
                    "WHERE ma.major_name = ?";

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, majorName);

            ResultSet resultSet = statement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt("student_id");
                String fullName = resultSet.getString("full_name");
                String email = resultSet.getString("email");

                java.sql.Date sqlDate = resultSet.getDate("date_of_birth");
                LocalDate date = sqlDate != null
                        ? sqlDate.toLocalDate()
                        : null;

                int majorId = resultSet.getInt("major_id");
                String name = resultSet.getString("major_name");
                Major major = new Major(majorId, name);

                Student student = new Student(
                        id, fullName, email, date, major
                );

                students.add(student);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }

        return students;
    }

    @Override
    public boolean checkPassword(String password) {
        if (password == null) {
            return false;
        }
        String regex = "^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$%^&+!])\\S{8,20}$";
        return password.matches(regex);
    }

    @Override
    public boolean checkEmailExists(String email, Integer id) {Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Student where email = ?";
            if(Objects.nonNull(id)){
                sql += "and account_id != ?";
            }
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, email);
            if(Objects.nonNull(id)){
                statement.setInt(2, id);
            }
            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
                return true;
            }
        } catch (Exception e){
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }

    @Override
    public boolean checkIdExists(int id) {
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Student where student_id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);

            ResultSet resultSet = statement.executeQuery();
            while (resultSet.next()){
                return true;
            }
        } catch (Exception e){
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return false;
    }
}
