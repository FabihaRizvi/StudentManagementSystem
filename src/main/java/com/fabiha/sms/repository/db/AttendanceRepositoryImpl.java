package com.fabiha.sms.repository.db;

import com.fabiha.sms.model.Attendance;
import com.fabiha.sms.repository.interfaces.AttendanceRepository;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AttendanceRepositoryImpl implements AttendanceRepository {
    private final Connection connection;

    public AttendanceRepositoryImpl(Connection connection){
        this.connection = connection;
    }
    @Override
    public void save(Attendance attendance) {
        String sql = "INSERT INTO attendance (enrollment_id, date, present) VALUES (?, ?, ?)";
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, attendance.getEnrollmentId());
            ps.setDate(2, Date.valueOf(attendance.getDate()));
            ps.setBoolean(3, attendance.isPresent());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Attendance> findByEnrollmentId(int enrollmentId) {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance where enrollment_id = ?";
        try(PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, enrollmentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()){
               list.add(new Attendance(
                       rs.getInt("attendance_id"),
                       rs.getInt("enrollment_id"),
                       rs.getDate("date").toLocalDate(),
                       rs.getBoolean("present")
               ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public List<Attendance> findAll() {
        List<Attendance> list = new ArrayList<>();
        String sql = "SELECT * FROM attendance";
        try(PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Attendance attendance = new Attendance();
                attendance.setAttendanceId(rs.getInt("attendance_id"));
                attendance.setEnrollmentId(rs.getInt("enrollment_id"));
                attendance.setDate(rs.getDate("date").toLocalDate());
                attendance.setPresent(rs.getBoolean("present"));
                list.add(attendance);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    @Override
    public void update(Attendance attendance) {
        String sql = "UPDATE attendance SET enrollment_id=?, date=?, present=? WHERE attendance_id=?";
        try (PreparedStatement ps = connection.prepareStatement(sql)){
            ps.setInt(1, attendance.getEnrollmentId());
            ps.setDate(2, Date.valueOf(attendance.getDate()));
            ps.setBoolean(3, attendance.isPresent());
            ps.setInt(4, attendance.getAttendanceId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
