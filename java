package model;

public class Student {
    private int id;
    private String name;
    private String course;
    private int marks;

    public Student() {}

    public Student(int id, String name, String course, int marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public int getMarks() { return marks; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setMarks(int marks) { this.marks = marks; }

    @Override
    public String toString() {
        return id + " | " + name + " | " + course + " | " + marks;
    }
}
package dao;
import java.sql.*;
import java.util.*;
import model.Student;

public class StudentDAO {
    private Connection conn;

    public StudentDAO() throws Exception {
        conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/studentdb", "root", "your_password");
    }

    // CREATE
    public void addStudent(Student s) throws SQLException {
        String query = "INSERT INTO students(name, course, marks) VALUES (?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, s.getName());
        ps.setString(2, s.getCourse());
        ps.setInt(3, s.getMarks());
        ps.executeUpdate();
    }

    // READ
    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM students");
        while (rs.next()) {
            list.add(new Student(rs.getInt("id"), rs.getString("name"),
                                 rs.getString("course"), rs.getInt("marks")));
        }
        return list;
    }

    // UPDATE
    public void updateStudent(Student s) throws SQLException {
        String query = "UPDATE students SET name=?, course=?, marks=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setString(1, s.getName());
        ps.setString(2, s.getCourse());
        ps.setInt(3, s.getMarks());
        ps.setInt(4, s.getId());
        ps.executeUpdate();
    }

    // DELETE
    public void deleteStudent(int id) throws SQLException {
        String query = "DELETE FROM students WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(query);
        ps.setInt(1, id);
        ps.executeUpdate();
    }
}
