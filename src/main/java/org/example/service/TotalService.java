package org.example.service;

import org.example.entity.Group;
import org.example.entity.Payment;
import org.example.entity.Student;
import org.example.repository.StudentRepo;

import java.util.*;

public class TotalService {
    private static TotalService instance;
    private TotalService() {}

    public static TotalService getInstance() {
        if (instance == null) {
            instance = new TotalService();
        }
        return instance;
    }

    private static final StudentRepo repository = StudentRepo.getInstance();



    public List<Group> getPaymentsByGroupId(int groupId) {
            List<Group> payments = repository.groupandstudentpayment(groupId);
            if (payments == null) {
                return new ArrayList<>(); // Null qaytmasligi uchun bo'sh list
            }
            return payments;
        }

    public List<Student> studentspayment() {
        List<Student> students = repository.showpaymentStudents();
        if (students == null) {
            return new ArrayList<>();
        }

        return students;
    }



    public Long totalgroupcount() {

        return repository.groupcount();
    }

    public Long studentcount() {
        return repository.studentcount();
    }

    public Payment maxstudentpayment() {
        return repository.maxstudentpayment();
    }

    public Group maxsgrouppayment() {

        return repository.maxsgrouppayment();
    }

    public Map<String, Object> getGroupWithMostStudents() {
        Map<String, Object> result = repository.getGroupWithMostStudents();
        if (result == null || result.isEmpty()) {

            Map<String, Object> emptyMap = new HashMap<>();
            emptyMap.put("error", "Hozircha hech qanday guruhda studentlar mavjud emas.");
            return emptyMap;
        }

        return result;
    }

}

