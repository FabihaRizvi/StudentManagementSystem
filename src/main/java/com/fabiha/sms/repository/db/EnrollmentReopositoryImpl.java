package com.fabiha.sms.repository.db;

import com.fabiha.sms.model.Enrollment;
import com.fabiha.sms.model.EnrollmentStatus;
import com.fabiha.sms.repository.interfaces.EnrollmentRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentReopositoryImpl implements EnrollmentRepository {
    private final Connection connection;

    public EnrollmentReopositoryImpl(Connection connection) {
        this.connection = connection;
    }

    public void save(Enrollment enrollment) {
        String sql = "INSERT INTO enrollment (student_id, offering_id, status) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, enrollment.getStdId());
            ps.setInt(2, enrollment.getOfferingId());
            ps.setString(3, enrollment.getStatus().name());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Enrollment findById(int id) {
        String sql = "SELECT * FROM enrollment where id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRowToEnrollment(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Enrollment> findAll() {
        List<Enrollment> list = new ArrayList<>();
        String sql = "SELECT * FROM enrollment";
        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRowToEnrollment(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void update(Enrollment enrollment) {
        String sql = "UPDATE enrollment SET status=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setString(1, enrollment.getStatus().name());
            ps.setInt(2, enrollment.getEnrollmentId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private Enrollment mapRowToEnrollment(ResultSet rs) throws SQLException {
        Enrollment e = new Enrollment(
                rs.getInt("id"),
                rs.getInt("student_id"),
                rs.getInt("offering_id"));
        e.setStatus(EnrollmentStatus.valueOf(rs.getString("status")));
        return e;
    }
}
