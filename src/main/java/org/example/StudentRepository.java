package org.example;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
public class StudentRepository {
    public void addStudent(Student student) throws Exception {
        Connection conn = DBConnection.getConnection();
        CallableStatement cs = conn.prepareCall("{CALL insertStudent(?,?,?,?,?)}");
        cs.setInt(1, student.getId());
        cs.setString(2, student.getName());
        cs.setInt(3, student.getAge());
        cs.setString(4, student.getDepartment());
        cs.setString(5, student.getEmail());
        cs.execute();
        conn.close();
    }

    public List<Student> getAllStudents() throws Exception {

        List<Student> students = new ArrayList<>();
        Connection conn = DBConnection.getConnection();

       CallableStatement cs = conn.prepareCall("{CALL getAllStudents()}");
        ResultSet rs = cs.executeQuery();

        while (rs.next()) {

            Student student = new Student();

            student.setId(rs.getInt("id"));
            student.setName(rs.getString("name"));
            student.setAge(rs.getInt("age"));
            student.setDepartment(rs.getString("department"));
            student.setEmail(rs.getString("email"));

            students.add(student);
        }
        rs.close();
        cs.close();
        conn.close();

        return students;
    }

    public Student getStudentById(int id) throws Exception {
        Connection conn = DBConnection.getConnection();
        CallableStatement cs = conn.prepareCall("{CALL getStudentById(?)}");
        cs.setInt(1, id);
        ResultSet rs = cs.executeQuery();
        if (rs.next()) {
            Student student = new Student();
            student.setId(rs.getInt("id"));
            student.setName(rs.getString("name"));
            student.setAge(rs.getInt("age"));
            student.setDepartment(rs.getString("department"));
            student.setEmail(rs.getString("email"));
            rs.close();
            cs.close();
            conn.close();
            return student;
        }
        rs.close();
        cs.close();
        conn.close();
        return null;
    }
    public boolean updateStudent(int id, Student updatedStudent)
            throws Exception {

        Connection conn = DBConnection.getConnection();

      CallableStatement cs = conn.prepareCall("{CALL updateStudent(?,?,?,?)}");


        cs.setString(1, updatedStudent.getName());
        cs.setInt(2, updatedStudent.getAge());
        cs.setString(3, updatedStudent.getDepartment());
        cs.setString(4, updatedStudent.getEmail());
        cs.setInt(5, id);

        int rows = cs.executeUpdate();
        cs.close();
        conn.close();

        return rows > 0;
    }
    public boolean deleteStudent(int id) throws Exception {
        Connection conn = DBConnection.getConnection();

       CallableStatement cs = conn.prepareCall("{CALL deletStudent(?)}");
        cs.setInt(1, id);
        int rows = cs.executeUpdate();
        cs.close();
        conn.close();
        return rows > 0;
    }
}
