package org.example.controller;
import org.example.dto.AddPaymentDto;
import org.example.dto.Adstudents;
import org.example.entity.Group;
import org.example.entity.Student;
import org.example.enums.PayType;
import org.example.service.Service;


import java.util.List;

import static org.example.utils.Util.*;
public class Controller {
 private static final TotalController t = TotalController.getInstance();

    public void start(){
        while (true) {
            System.out.println("""
                    STUDY CENTER WELCOME""");

            System.out.println("""
                    1 Add gruoups
                    2 Show gruoups
                    3 Add student
                    4 Show student
                    5 TOTAL
                    0 Back""");
            switch (getInt("Choose")){
                case 1-> addgroups();
                case 2 -> showgroups();
                case 3 -> addstudents();
                case 4 -> showstudents();
                case 5-> t.totalMenu();
                case 0 -> {
                    return;
                }
                default -> {
                    System.out.println("Invalid Input");
                }
            }
        }
    }

    private void showstudents() {
        System.out.println("""
                SHOW STUDENTS""");
        List<Student> studentList = service.showStudents();

        for (Student student : studentList) {
            System.out.println(student);
        }

    }

    private void addstudents() {
      try{
          String name = getStr("Enter your name");
          int age = getInt("Enter your age");
          Long amount = getLong("Enter your amount");
          boolean test = service.addstudents(new Adstudents(name,age,amount));
          if(test){
              System.out.println("Student added successfully");
          }else {
              System.out.println("Student not added successfully");
          }
      }catch (Exception e){
          System.out.println("Invalid Input");
      }
    }


    private static final Service service = Service.getInstance();

    private void showgroups() {
        System.out.println("Show groups");

        List<Group> groups = service.showgroup();
        for (Group g : groups) {
            System.out.println(g.getId() + " " + g.getGroupName());
        }

        int groupId = getInt("Choose group id");

        while (true) {
            System.out.println("""
                1 Add student
                2 Show student
                0 Back
                """);

            switch (getInt("Choose")) {
                case 1 -> addstudent(groupId);
                case 2 -> showstudent(groupId);
                case 0 -> {
                    return;
                }
            }
        }
    }


    private void showstudent(int groupId) {
        List<Student> studentList = service.groupIdStudent(groupId);
        for (Student student : studentList) {
            System.out.println(student);
        }
        int id= getInt("Choose student id");
        Long amount = getLong("Enter your payment");
         boolean test = service.addpayment(new AddPaymentDto(0,amount, PayType.PLUS, id));
         if(test){
             System.out.println("Payment added successfully");
         }else  {
             System.out.println("Payment not added successfully");
         }

    }

    private void addstudent(int groupid) {
        try {

            List<Student> studentList = service.nogroupId();
            for (Student student : studentList) {
                System.out.println(student);
            }
            int id = getInt("Choose student id");
            boolean addsutdent = service.addsutdent(id, groupid);
            if (addsutdent) {
                System.out.println(groupid +  " Student added successfully");
            } else {
                System.out.println("Student not added successfully");
            }
        }catch (Exception e){
            System.out.println("Invalid Input");
        }


    }


    private void addgroups() {
     String name  = getStr("Enter group name: ");
     boolean test = service.addgroup(name);
     if(test){
         System.out.println("Add gruoups");
     }else {
         System.out.println("Add gruoups failed");
     }

    }
}
