package com.student.management;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentManager {
    private Connection connection;

    public StudentManager() {
        connection = DatabaseConnection.getConnection();
    }

    // 1. 添加学生
    public boolean addStudent(Student student) {
        String sql = "INSERT INTO student (name, gender, class_name, math_score, java_score, english_score) VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getGender());
            pstmt.setString(3, student.getClassName());
            pstmt.setDouble(4, student.getMathScore());
            pstmt.setDouble(5, student.getJavaScore());
            pstmt.setDouble(6, student.getEnglishScore());

            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("添加学生失败: " + e.getMessage());
            return false;
        }
    }

    // 2. 根据ID查询学生
    public Student getStudentById(int id) {
        String sql = "SELECT * FROM student WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return extractStudentFromResultSet(rs);
            }
        } catch (SQLException e) {
            System.err.println("查询学生失败: " + e.getMessage());
        }
        return null;
    }

    // 3. 显示所有学生
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM student ORDER BY id";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                students.add(extractStudentFromResultSet(rs));
            }
        } catch (SQLException e) {
            System.err.println("获取所有学生失败: " + e.getMessage());
        }
        return students;
    }

    // 4. 计算平均分（各科目）
    public void calculateAverageScores() {
        String sql = "SELECT " +
                "AVG(math_score) as avg_math, " +
                "AVG(java_score) as avg_java, " +
                "AVG(english_score) as avg_english " +
                "FROM student";

        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            if (rs.next()) {
                System.out.println("\n=== 各科目平均分 ===");
                System.out.printf("数学平均分: %.2f\n", rs.getDouble("avg_math"));
                System.out.printf("Java平均分: %.2f\n", rs.getDouble("avg_java"));
                System.out.printf("英语平均分: %.2f\n", rs.getDouble("avg_english"));
            }
        } catch (SQLException e) {
            System.err.println("计算平均分失败: " + e.getMessage());
        }
    }

    // 5. 更新学生信息
    public boolean updateStudent(Student student) {
        String sql = "UPDATE student SET name = ?, gender = ?, class_name = ?, " +
                "math_score = ?, java_score = ?, english_score = ? WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getGender());
            pstmt.setString(3, student.getClassName());
            pstmt.setDouble(4, student.getMathScore());
            pstmt.setDouble(5, student.getJavaScore());
            pstmt.setDouble(6, student.getEnglishScore());
            pstmt.setInt(7, student.getId());

            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("更新学生失败: " + e.getMessage());
            return false;
        }
    }

    // 6. 删除学生
    public boolean deleteStudent(int id) {
        String sql = "DELETE FROM student WHERE id = ?";

        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            int rows = pstmt.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            System.err.println("删除学生失败: " + e.getMessage());
            return false;
        }
    }

    // 辅助方法：从ResultSet提取Student对象
    private Student extractStudentFromResultSet(ResultSet rs) throws SQLException {
        Student student = new Student();
        student.setId(rs.getInt("id"));
        student.setName(rs.getString("name"));
        student.setGender(rs.getString("gender"));
        student.setClassName(rs.getString("class_name"));
        student.setMathScore(rs.getDouble("math_score"));
        student.setJavaScore(rs.getDouble("java_score"));
        student.setEnglishScore(rs.getDouble("english_score"));
        return student;
    }
}