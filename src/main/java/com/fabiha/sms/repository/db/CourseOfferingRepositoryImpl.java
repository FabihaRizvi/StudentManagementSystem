package com.fabiha.sms.repository.db;

import com.fabiha.sms.model.Course;
import com.fabiha.sms.model.CourseOffering;
import com.fabiha.sms.model.Instructor;
import com.fabiha.sms.repository.interfaces.CourseOfferingRepository;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class CourseOfferingRepositoryImpl implements CourseOfferingRepository {
    private final Connection connection;

    public CourseOfferingRepositoryImpl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(CourseOffering offering) {
        String sql = "INSERT INTO course_offering (course_id, instructor_id, semester, academic_year, max_students) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, offering.getCourse().getCourseId());
            ps.setInt(2, offering.getInstructor().getInstructorId());
            ps.setInt(3, offering.getSemester());
            ps.setInt(4, offering.getYear());
            ps.setInt(5, offering.getMaxStudents());
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                offering.setOfferingId(rs.getInt(1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public CourseOffering findById(int id) {
        String sql = "SELECT co.*, c.course_code, c.course_title, c.credit_hours, i.full_name, i.email, i.contact, i.department, i.status as i_status "
                +
                "FROM course_offering co " +
                "JOIN course c ON co.course_id = c.id " +
                "LEFT JOIN instructor i ON co.instructor_id = i.id " +
                "WHERE co.id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRowToOfferingExtended(rs);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<CourseOffering> findAll() {
        List<CourseOffering> list = new ArrayList<>();
        String sql = "SELECT co.*, c.course_code, c.course_title, c.credit_hours, i.full_name, i.email, i.contact, i.department, i.status as i_status "
                +
                "FROM course_offering co " +
                "JOIN course c ON co.course_id = c.id " +
                "LEFT JOIN instructor i ON co.instructor_id = i.id";
        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRowToOfferingExtended(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void update(CourseOffering offering) {
        String sql = "UPDATE course_offering SET instructor_id=?, semester=?, academic_year=?, max_students=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, offering.getInstructor().getInstructorId());
            ps.setInt(2, offering.getSemester());
            ps.setInt(3, offering.getYear());
            ps.setInt(4, offering.getMaxStudents());
            ps.setInt(5, offering.getOfferingId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private CourseOffering mapRowToOfferingExtended(ResultSet rs) throws SQLException {
        Course course = new Course(
                rs.getInt("course_id"),
                rs.getString("course_code"),
                rs.getString("course_title"),
                rs.getInt("credit_hours"));
        Instructor instructor = null;
        int instructorId = rs.getInt("instructor_id");
        if (!rs.wasNull()) {
            instructor = new Instructor(
                    instructorId,
                    rs.getString("full_name"),
                    rs.getString("email"),
                    rs.getString("contact"),
                    rs.getString("department"),
                    rs.getString("i_status"));
        }
        return new CourseOffering(
                rs.getInt("id"),
                course,
                rs.getInt("semester"),
                rs.getInt("academic_year"),
                instructor,
                rs.getInt("max_students"));
    }
}
