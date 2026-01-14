package com.student.management;

public class Student {
    private int id;
    private String name;
    private String gender;
    private String className;
    private double mathScore;
    private double javaScore;
    private double englishScore;

    // 构造方法
    public Student() {}

    public Student(String name, String gender, String className,
                   double mathScore, double javaScore, double englishScore) {
        this.name = name;
        this.gender = gender;
        this.className = className;
        this.mathScore = mathScore;
        this.javaScore = javaScore;
        this.englishScore = englishScore;
    }

    // Getter和Setter方法
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public double getMathScore() {
        return mathScore;
    }

    public void setMathScore(double mathScore) {
        this.mathScore = mathScore;
    }

    public double getJavaScore() {
        return javaScore;
    }

    public void setJavaScore(double javaScore) {
        this.javaScore = javaScore;
    }

    public double getEnglishScore() {
        return englishScore;
    }

    public void setEnglishScore(double englishScore) {
        this.englishScore = englishScore;
    }

    // 计算平均分
    public double getAverageScore() {
        return (mathScore + javaScore + englishScore) / 3;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | 姓名: %s | 性别: %s | 班级: %s | 数学: %.1f | Java: %.1f | 英语: %.1f | 平均分: %.1f",
                id, name, gender, className, mathScore, javaScore, englishScore, getAverageScore());
    }
}