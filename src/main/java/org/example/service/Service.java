package org.example.service;

import org.example.dto.AddPaymentDto;
import org.example.dto.Adstudents;
import org.example.entity.Group;
import org.example.entity.Payment;
import org.example.entity.Student;
import org.example.repository.StudentRepo;

import java.util.List;
import java.util.UUID;

public class Service {
 private static Service instance;
 private Service() {}
    public static Service getInstance() {
     if (instance == null) {
         instance = new Service();
     }
     return instance;
    }
private final static StudentRepo repository = StudentRepo.getInstance();


    public boolean addgroup(String name) {
        Group group = new Group();
        group.setId(0);
        group.setGroupName(name);
        group.setStudentId(0);
        group.setAmount(0);
        return repository.savegroup(group);
    }

    public List<Group> showgroup() {
        return repository.showgrpup();
    }

    public boolean addstudents(Adstudents adstudents) {
        Student student = new Student();
        student.setId(0);
        student.setName(adstudents.name());
        student.setAge(adstudents.age());
        student.setAmount(adstudents.amount());
        student.setGroupId(0);
        return repository.save(student);
    }

    public List<Student> showStudents() {
        return repository.showStudents();
    }

    public boolean addsutdent(int id, int groupdId) {
        List<Student> students = repository.getallStudent();

        for (Student student : students) {
            if(student.getId() == id){
                return repository.addstudent(id, groupdId);
            }
        }
return false;
    }

    public List<Student> nogroupId() {

        return repository.notgroupIdStudent();
    }

    public boolean addpayment(AddPaymentDto addPaymentDto) {
        return repository.addpayment(addPaymentDto.studentId(), addPaymentDto.amount());

    }

    public List<Student> groupIdStudent(int groupId) {
        return repository.groupIdStudent(groupId);
    }
}
