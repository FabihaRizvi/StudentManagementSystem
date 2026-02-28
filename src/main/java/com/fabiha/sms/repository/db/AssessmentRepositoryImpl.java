package com.fabiha.sms.repository.db;

import com.fabiha.sms.model.Assessment;
import com.fabiha.sms.repository.interfaces.AssessmentRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssessmentRepositoryImpl implements AssessmentRepository {
    private final Connection connection;

    public AssessmentRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Assessment assessment) {
        String sql = "INSERT INTO assessment "
                + "(enrollment_id, quiz_marks, assignment_marks, mid_marks, final_marks, total_marks, grade)" +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, assessment.getEnrollmentId());
            ps.setDouble(2, assessment.getQuizMarks());
            ps.setDouble(3, assessment.getAssignmentMarks());
            ps.setDouble(4, assessment.getMidMarks());
            ps.setDouble(5, assessment.getFinalMarks());
            ps.setDouble(6, assessment.getTotalMarks());
            ps.setString(7, assessment.getGrade());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                assessment.setAssessmentId(rs.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public Assessment findByEnrollmentId(int enrollmentId) {
        String sql = "SELECT * FROM assessment where enrollment_id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, enrollmentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new Assessment(
                        rs.getInt("assessment_id"),
                        rs.getInt("enrollment_id"),
                        rs.getDouble("quiz_marks"),
                        rs.getDouble("assignment_marks"),
                        rs.getDouble("mid_marks"),
                        rs.getDouble("final_marks"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Assessment> findAll() {
        List<Assessment> list = new ArrayList<>();
        String sql = "SELECT * FROM assessment";
        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Assessment(
                        rs.getInt("assessment_id"),
                        rs.getInt("enrollment_id"),
                        rs.getDouble("quiz_marks"),
                        rs.getDouble("assignment_marks"),
                        rs.getDouble("mid_marks"),
                        rs.getDouble("final_marks")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void update(Assessment assessment) {
        String sql = "UPDATE assessment SET quiz_marks=?, assignment_marks=?, mid_marks=?, final_marks=?, total_marks=?, grade=? WHERE enrollment_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setDouble(1, assessment.getQuizMarks());
            ps.setDouble(2, assessment.getAssignmentMarks());
            ps.setDouble(3, assessment.getMidMarks());
            ps.setDouble(4, assessment.getFinalMarks());
            ps.setDouble(5, assessment.getTotalMarks());
            ps.setString(6, assessment.getGrade());
            ps.setInt(7, assessment.getEnrollmentId());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
