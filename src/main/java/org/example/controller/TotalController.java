package org.example.controller;

import org.example.dto.StudentPaymentDTO;
import org.example.entity.Group;
import org.example.entity.Payment;
import org.example.entity.Student;
import org.example.service.Service;
import org.example.service.TotalService;
import  static org.example.utils.Util.*;

import java.lang.reflect.UndeclaredThrowableException;
import java.util.List;
import java.util.Map;

public class TotalController {
   private static TotalController totalController;
    private TotalController(){}

    public static TotalController getInstance(){
        if(totalController==null){
            totalController=new TotalController();
        }
        return totalController;
    }


    private static final TotalService service = TotalService.getInstance();
    private static final Service servis= Service.getInstance();

    public  void totalMenu(){
        System.out.println("""
                -----------------------------------MENU----------------------------------------""");
        while (true){
            System.out.println("""
                    1 Har bir guruhdagi studentlarni  paymentini aniqlash va Jamini aniqlash
                    2 Har bir studentni paymentini aniqlash
                    3 Gruhni nomi va studentlar nomi  chiqarish va Jamini aniqlash
                    4 Eng ko‘p payment qilgan student
                    5 Eng ko‘p payment qilgan guruh
                    6 Eng ko‘p studeni bor guruh
                    0 -> back""");

            switch (getInt("Choose")){
                case 1-> groupPaymentandTotal();
                case 2 -> paymentstudents();
                case 3-> groupnameandstudent();
                case 4-> maxpaymentstudent();
                case 5-> maxpaymentgroup();
                case 6-> maxstudentgroup();
                case 0-> {
                    return;
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private void maxstudentgroup() {
        System.out.println("------------Max  groups student -------------");
        Map<String, Object> groupWithMostStudents = service.getGroupWithMostStudents();
        if (groupWithMostStudents == null || groupWithMostStudents.isEmpty()) return;
        groupWithMostStudents.forEach((s, o) ->  System.out.println(s + " " + o));
    }


    private void maxpaymentgroup() {
Group group = service.maxsgrouppayment();
        System.out.println("------------Max payment group-------------");
        System.out.println(group);
    }


    private void maxpaymentstudent() {
        Payment payment = service.maxstudentpayment();

        System.out.println("------------Max payment students-------------");
        System.out.println(payment);
    }

    private void groupnameandstudent() {
        List<Group> showgroup = servis.showgroup();

        System.out.println("--------------Show group name--------------");
        for (Group group : showgroup) {
            System.out.println(group.getGroupName());
        }

        System.out.println("---------------Show student name--------------");
        List<Student> studentList = servis.showStudents();
        for (Student student : studentList) {
            System.out.println(student.getName());
        }

        System.out.println("---------------Tota group and student --------------");

         Long stats = service.totalgroupcount();
         Long studentcount= service.studentcount();
         long total = stats+studentcount;


        System.out.println("Guruhlar soni: " + stats);
        System.out.println("Studentlar soni: " + studentcount);

        System.out.println("Jami : " + total);

    }





    private void paymentstudents() {


        System.out.println(" --------------Show students payment----------------- ");
        List<Student>  groupList1 = service.studentspayment();
        for (Student student : groupList1) {
            System.out.println(student);
        }

    }

    private void groupPaymentandTotal() {
        List<Group> showgroup = servis.showgroup();
        for (Group group : showgroup) {
            System.out.println(group.getGroupName());
        }
        int groupId = getInt("Guruh ID sini tanlang: ");

        List<Group> groupList = service.getPaymentsByGroupId(groupId);

        if (groupList.isEmpty()) {
            System.out.println("Ushbu guruhda to'lovlar topilmadi.");
            return;
        }

        long totalPayment = 0;
        System.out.println("\n--- Guruh to'lovlari ro'yxati ---");

        for (Group g : groupList) {
            System.out.println("Talaba ID: " + g.getStudentId() + " | To'lov: " + g.getAmount());
            totalPayment += g.getAmount(); // Summani Java'da hisoblaymiz
        }

        System.out.println("---------------------------------");
        System.out.println("Jami summa: " + totalPayment);
    }






}
