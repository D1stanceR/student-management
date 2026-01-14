package com.student.management;

import java.util.List;
import java.util.Scanner;

public class Main {
    private static StudentManager manager = new StudentManager();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        showMenu();
    }

    private static void showMenu() {
        while (true) {
            System.out.println("\n=== 学生管理系统 ===");
            System.out.println("1. 添加学生");
            System.out.println("2. 查询学生");
            System.out.println("3. 显示所有学生");
            System.out.println("4. 更新学生信息");
            System.out.println("5. 删除学生");
            System.out.println("6. 计算平均分");
            System.out.println("7. 退出系统");
            System.out.print("请选择操作 (1-7): ");

            int choice = getIntInput();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    searchStudent();
                    break;
                case 3:
                    displayAllStudents();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deleteStudent();
                    break;
                case 6:
                    manager.calculateAverageScores();
                    break;
                case 7:
                    System.out.println("感谢使用，再见！");
                    DatabaseConnection.closeConnection();
                    System.exit(0);
                default:
                    System.out.println("无效选择，请重新输入！");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n--- 添加学生 ---");

        System.out.print("姓名: ");
        String name = scanner.nextLine();

        System.out.print("性别: ");
        String gender = scanner.nextLine();

        System.out.print("班级: ");
        String className = scanner.nextLine();

        System.out.print("数学成绩: ");
        double mathScore = getDoubleInput();

        System.out.print("Java成绩: ");
        double javaScore = getDoubleInput();

        System.out.print("英语成绩: ");
        double englishScore = getDoubleInput();

        Student student = new Student(name, gender, className, mathScore, javaScore, englishScore);

        if (manager.addStudent(student)) {
            System.out.println("学生添加成功！");
        } else {
            System.out.println("学生添加失败！");
        }
    }

    private static void searchStudent() {
        System.out.print("\n请输入学生ID: ");
        int id = getIntInput();

        Student student = manager.getStudentById(id);
        if (student != null) {
            System.out.println("\n找到学生信息:");
            System.out.println(student);
        } else {
            System.out.println("未找到ID为 " + id + " 的学生");
        }
    }

    private static void displayAllStudents() {
        List<Student> students = manager.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("\n暂无学生记录");
        } else {
            System.out.println("\n=== 所有学生信息 ===");
            System.out.println("编号\t姓名\t性别\t班级\t数学\tJava\t英语\t平均分");
            System.out.println("------------------------------------------------------------");

            for (Student student : students) {
                System.out.printf("%d\t%s\t%s\t%s\t%.1f\t%.1f\t%.1f\t%.1f\n",
                        student.getId(),
                        student.getName(),
                        student.getGender(),
                        student.getClassName(),
                        student.getMathScore(),
                        student.getJavaScore(),
                        student.getEnglishScore(),
                        student.getAverageScore());
            }
            System.out.println("总计: " + students.size() + " 名学生");
        }
    }

    private static void updateStudent() {
        System.out.print("\n请输入要更新的学生ID: ");
        int id = getIntInput();

        Student student = manager.getStudentById(id);
        if (student == null) {
            System.out.println("未找到该学生");
            return;
        }

        System.out.println("当前信息: " + student);
        System.out.println("\n--- 请输入新信息 ---");

        System.out.print("姓名 (" + student.getName() + "): ");
        String name = scanner.nextLine();
        if (!name.trim().isEmpty()) student.setName(name);

        System.out.print("性别 (" + student.getGender() + "): ");
        String gender = scanner.nextLine();
        if (!gender.trim().isEmpty()) student.setGender(gender);

        System.out.print("班级 (" + student.getClassName() + "): ");
        String className = scanner.nextLine();
        if (!className.trim().isEmpty()) student.setClassName(className);

        System.out.print("数学成绩 (" + student.getMathScore() + "): ");
        String mathInput = scanner.nextLine();
        if (!mathInput.trim().isEmpty()) student.setMathScore(Double.parseDouble(mathInput));

        System.out.print("Java成绩 (" + student.getJavaScore() + "): ");
        String javaInput = scanner.nextLine();
        if (!javaInput.trim().isEmpty()) student.setJavaScore(Double.parseDouble(javaInput));

        System.out.print("英语成绩 (" + student.getEnglishScore() + "): ");
        String englishInput = scanner.nextLine();
        if (!englishInput.trim().isEmpty()) student.setEnglishScore(Double.parseDouble(englishInput));

        if (manager.updateStudent(student)) {
            System.out.println("学生信息更新成功！");
        } else {
            System.out.println("更新失败！");
        }
    }

    private static void deleteStudent() {
        System.out.print("\n请输入要删除的学生ID: ");
        int id = getIntInput();

        System.out.print("确认删除学生ID " + id + "? (y/n): ");
        String confirm = scanner.nextLine();

        if (confirm.equalsIgnoreCase("y")) {
            if (manager.deleteStudent(id)) {
                System.out.println("学生删除成功！");
            } else {
                System.out.println("删除失败！");
            }
        } else {
            System.out.println("已取消删除操作");
        }
    }

    // 输入辅助方法
    private static int getIntInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("请输入有效的数字: ");
            }
        }
    }

    private static double getDoubleInput() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("请输入有效的分数: ");
            }
        }
    }
}