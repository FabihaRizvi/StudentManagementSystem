package com.fabiha.sms.repository.db;

import com.fabiha.sms.model.Instructor;
import com.fabiha.sms.repository.interfaces.InstructorRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class InstructorRepositoryImpl implements InstructorRepository {

    private final Connection connection;

    public InstructorRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Instructor instructor) {
        String sql = "INSERT INTO instructor (full_name, email, contact, department, status) VALUES(?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, instructor.getFullName());
            ps.setString(2, instructor.getEmail());
            ps.setString(3, instructor.getContact());
            ps.setString(4, instructor.getDepartment());
            ps.setString(5, instructor.getStatus());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                instructor.setInstructorId(rs.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Instructor findById(int id) {
        String sql = "SELECT * FROM instructor where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRowToInstructor(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Instructor> findAll() {
        List<Instructor> list = new ArrayList<>();
        String sql = "SELECT * FROM instructor";
        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRowToInstructor(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void update(Instructor instructor) {
        String sql = "UPDATE instructor SET full_name=?, email=?, contact=?, department=?, status=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, instructor.getFullName());
            ps.setString(2, instructor.getEmail());
            ps.setString(3, instructor.getContact());
            ps.setString(4, instructor.getDepartment());
            ps.setString(5, instructor.getStatus());
            ps.setInt(6, instructor.getInstructorId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM instructor WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private Instructor mapRowToInstructor(ResultSet rs) throws SQLException {
        Instructor instructor = new Instructor();
        instructor.setInstructorId(rs.getInt("id"));
        instructor.setFullName(rs.getString("full_name"));
        instructor.setEmail(rs.getString("email"));
        instructor.setContact(rs.getString("contact"));
        instructor.setDepartment(rs.getString("department"));
        instructor.setStatus(rs.getString("status"));
        return instructor;
    }
}
