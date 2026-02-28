package com.fabiha.sms.repository.db;

import com.fabiha.sms.model.Address;
import com.fabiha.sms.model.Student;
import com.fabiha.sms.model.StudentStatus;
import com.fabiha.sms.repository.interfaces.StudentRepository;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryH2Impl implements StudentRepository {

    private final Connection connection;

    public StudentRepositoryH2Impl(Connection connection) {
        this.connection = connection;
    }

    @Override
    public void save(Student student) {
        String sql = "INSERT INTO students (roll_no, full_name, email, contact, address, dob, department, semester, academic_year, admission_date, status)"
                +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, student.getRollNo());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getContact());
            ps.setString(5, student.getAddress() != null ? student.getAddress().toString() : null);
            ps.setDate(6, student.getDob() != null ? Date.valueOf(student.getDob()) : null);
            ps.setString(7, student.getDepartment());
            ps.setInt(8, student.getSemester());
            ps.setInt(9, student.getAcademicYear());
            ps.setDate(10, student.getAdmissionDate() != null ? Date.valueOf(student.getAdmissionDate()) : null);
            ps.setString(11, student.getStatus().name());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                student.setStdId(rs.getInt(1));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Student findById(int studentId) {
        String sql = "SELECT * FROM students WHERE id = ?";

        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRowToStudent(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Student> findAll() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (PreparedStatement ps = connection.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                students.add(mapRowToStudent(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    @Override
    public void deletedById(int studentId) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void update(Student student) {
        String sql = "UPDATE students SET roll_no=?, full_name=?, email=?, contact=?, address=?, department=?, semester=?, academic_year=?, status=? WHERE id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)) {
            ps.setInt(1, student.getRollNo());
            ps.setString(2, student.getFullName());
            ps.setString(3, student.getEmail());
            ps.setString(4, student.getContact());
            ps.setString(5, student.getAddress() != null ? student.getAddress().toString() : null);
            ps.setString(6, student.getDepartment());
            ps.setInt(7, student.getSemester());
            ps.setInt(8, student.getAcademicYear());
            ps.setString(9, student.getStatus().name());
            ps.setInt(10, student.getStdId());

            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    private Student mapRowToStudent(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("id"),
                rs.getInt("roll_no"),
                rs.getString("full_name"),
                rs.getString("email"),
                rs.getString("contact"),
                new Address(rs.getString("address")),
                rs.getDate("dob") != null ? rs.getDate("dob").toLocalDate() : null,
                rs.getString("department"),
                rs.getInt("semester"),
                rs.getInt("academic_year"),
                rs.getDate("admission_date") != null ? rs.getDate("admission_date").toLocalDate() : null,
                StudentStatus.valueOf(rs.getString("status")));
    }
}
