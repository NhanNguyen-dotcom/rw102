package backend.repository.impl;

import backend.repository.IMajorRepository;
import entity.Major;
import utils.JDBCUtils;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MajorRepositoryImpl implements IMajorRepository {
    @Override
    public List<Major> findAll() {
        List<Major> majors = new ArrayList<>();
        Connection connection = null;
        try {
            connection = JDBCUtils.getConnection();
            String sql = "select * from Major";
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            while (resultSet.next()){
                int majorId = resultSet.getInt("major_id");
                String majorName = resultSet.getString("major_name");
                Major major = new Major(majorId, majorName);
                majors.add(major);
            }
        }catch (Exception e){
            e.printStackTrace();
        } finally {
            JDBCUtils.closeConnection(connection);
        }
        return majors;
    }
}
