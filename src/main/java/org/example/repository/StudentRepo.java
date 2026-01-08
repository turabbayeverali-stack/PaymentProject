package org.example.repository;

import lombok.SneakyThrows;
import org.example.db.DbConfig;
import org.example.dto.StudentPaymentDTO;
import org.example.entity.Group;
import org.example.entity.Payment;
import org.example.entity.Student;
import org.example.enums.PayType;


import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;

import static org.example.enums.PayType.PLUS;


public class StudentRepo {
    private static StudentRepo studentRepo;

    private StudentRepo() {
    }

    public static StudentRepo getInstance() {
        if (studentRepo == null) {
            studentRepo = new StudentRepo();
        }
        return studentRepo;
    }


    public boolean save(Student student) {
        String query = "insert into student ( username,age,amount ) values (?,?,?)";
        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, student.getName());
            ps.setInt(2, student.getAge());
            ps.setLong(3, student.getAmount());
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


    public List<Student> showStudents() {
        List<Student> studentList = new ArrayList<>();
        String query = "select * from student ";
        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student student = new Student();
                    student.setId(rs.getInt("id"));
                    student.setName(rs.getString("username"));
                    student.setAge(rs.getInt("age"));
                    student.setAmount(rs.getLong("amount"));
                    student.setGroupId(rs.getInt("group_id"));
                    studentList.add(student);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentList;
    }

    public boolean savegroup(Group group) {
        String query = "insert into groups ( name,  amount) values (?,?)";
        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setString(1, group.getGroupName());
            ps.setLong(2, 0L);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }

    }

    public List<Group> showgrpup() {
        String query = "select id, name, amount from groups";
        List<Group> groups = new ArrayList<>();

        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Group group = new Group();
                group.setId(rs.getInt("id"));
                group.setGroupName(rs.getString("name"));
                group.setAmount(rs.getLong("amount"));
                groups.add(group);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return groups;
    }

    @SneakyThrows
    public List<Student> getallStudent() {
        List<Student> students = new ArrayList<>();
        String query = "select * from student ";
        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student student = new Student();
                    student.setId(rs.getInt("id"));
                    student.setName(rs.getString("username"));
                    student.setAge(rs.getInt("age"));
                    student.setAmount(rs.getLong("amount"));
                    students.add(student);
                }
            }
        }
        return students;
    }

    public boolean addstudent(int id, int groupdId) {
        String query = " update student set  group_id = ? where id = ?  and group_id = 0 ";
        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, groupdId);
            ps.setInt(2, id);
            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Student> notgroupIdStudent() {
        String query = "select * from student where group_id = 0";
        List<Student> students = new ArrayList<>();
        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("username"));
                student.setAge(rs.getInt("age"));
                student.setAmount(rs.getLong("amount"));
                student.setGroupId(rs.getInt("group_id"));
                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return students;
    }

    public boolean addpayment(int studentId, Long amount) {
        // 1. Talabani qidirish
        List<Student> students = getallStudent();
        Student student = students.stream()
                .filter(s -> s.getId() == studentId)
                .findFirst()
                .orElse(null);

        // 2. Talaba mavjudligini va pul miqdorini tekshirish
        if (student == null || amount == null || student.getAmount() == null) {
            return false;
        }

        if (amount > student.getAmount()) {
            return false;
        }

        // 3. SQL so'rovi (Sintaktik tuzatilgan)
        String query = "INSERT INTO payment (studentid, amount) VALUES (?, ?)";

        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, studentId);
            ps.setLong(2, amount);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            // Xatoni konsolga chiqarish (yoki logger ishlating)
            e.printStackTrace();
            return false;
        }
    }


    public List<Student> groupIdStudent(int groupId) {
        String query = "select * from student where group_id = ?";
        List<Student> students = new ArrayList<>();
        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {
            ps.setInt(1, groupId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("username"));
                student.setAge(rs.getInt("age"));
                student.setAmount(rs.getLong("amount"));
                student.setGroupId(rs.getInt("group_id"));
                students.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return students;
    }


    public List<Group> groupandstudentpayment(int groupId) {
        List<Group> result = new ArrayList<>();
        // SQL join orqali barcha kerakli ma'lumotlarni bitta so'rovda olamiz
        String query = "SELECT s.id AS student_id, p.amount, g.id AS group_id, g.name AS group_name " +
                "FROM student s " +
                "JOIN payment p ON s.id = p.studentid " +
                "JOIN groups g ON s.group_id = g.id " +
                "WHERE s.group_id = ?";

        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query)) {

            ps.setInt(1, groupId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Group group = new Group();
                    group.setId(rs.getInt("group_id"));
                    group.setGroupName(rs.getString("group_name"));
                    group.setStudentId(rs.getInt("student_id"));
                    group.setAmount(rs.getLong("amount"));
                    result.add(group);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return result;
    }


    public List<Student> showpaymentStudents() {
        List<Student> students = new ArrayList<>();

        // Bu so'rov "Student ID si Payment jadvalida mavjud bo'lgan barcha studentlarni olib kel" degani
        String query = "SELECT * FROM student WHERE id IN (SELECT studentid FROM payment)";

        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Student student = new Student();
                student.setId(rs.getInt("id"));
                student.setName(rs.getString("username"));
                student.setAge(rs.getInt("age"));
                student.setGroupId(rs.getInt("group_id"));
                student.setAmount(rs.getLong("amount"));


                students.add(student);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }



    public Long groupcount() {
        String query = "select count(*) from groups;";
        try(Connection connection = DbConfig.getConnection();
        PreparedStatement ps= connection.prepareStatement(query)){
            ResultSet resultSet = ps.executeQuery();
            while (resultSet.next()) {
                Long count = resultSet.getLong(1);
                return count;
            }

        }catch (SQLException e){
            e.printStackTrace();


        }
        return 0L;
    }

    public Long studentcount() {
        String query = "select count(*) from student;";
        try(Connection connection = DbConfig.getConnection();
            PreparedStatement ps= connection.prepareStatement(query)){
            ResultSet resultSet = ps.executeQuery();
            while (resultSet.next()) {
                Long count = resultSet.getLong(1);
                return count;
            }

        }catch (SQLException e){
            e.printStackTrace();


        }
        return 0L;

    }

    public Payment maxstudentpayment() {
        String query = "SELECT * FROM payment WHERE amount = (SELECT MAX(amount) FROM payment) limit 3;";


        try(Connection connection = DbConfig.getConnection();
        PreparedStatement ps= connection.prepareStatement(query)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                String payTypeStr = rs.getString("paytype");

                Payment payment = new Payment();
                payment.setId(rs.getInt("id"));
                payment.setAmount(rs.getLong("amount"));
                payment.setPaytype(PayType.valueOf(payTypeStr.toUpperCase()));
                payment.setStudentId(rs.getInt("studentid"));
               return payment;
            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }

    public Group maxsgrouppayment() {
        String query = "SELECT g.id, g.name, p.amount, p.studentid " +
                "FROM payment p " +
                "JOIN student s ON p.studentid = s.id " +
                "JOIN groups g ON s.group_id = g.id " +
                "WHERE p.amount = (SELECT MAX(amount) FROM payment) " +
                "LIMIT 1";
        try(Connection connection = DbConfig.getConnection();
            PreparedStatement ps= connection.prepareStatement(query)){
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
               Group group = new Group();
               group.setId(rs.getInt("id"));
               group.setGroupName(rs.getString("name"));
                group.setAmount(rs.getLong("amount"));
               group.setStudentId(rs.getInt("studentid"));
               return group;

            }
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;

    }

    public Map<String, Object> getGroupWithMostStudents() {
        String query = "SELECT g.id, g.name AS group_name, COUNT(s.id) AS student_count " +
                "FROM \"groups\" g " +
                "JOIN student s ON g.id = s.group_id " +
                "GROUP BY g.id, g.name " +
                "ORDER BY student_count DESC " +
                "LIMIT 1";

        try (Connection connection = DbConfig.getConnection();
             PreparedStatement ps = connection.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                Map<String, Object> result = new HashMap<>();
                result.put("groupId", rs.getInt("id"));
                result.put("groupName", rs.getString("group_name"));
                result.put("studentCount", rs.getLong("student_count"));
                return result;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

}





