package com.fabiha.sms.loader;
import com.fabiha.sms.model.*;
import com.fabiha.sms.repository.interfaces.StudentRepository;
import java.time.LocalDate;

public class DataInitializer {
    public static void loadStudents(StudentRepository studentRepository){
        Address add1 = new Address("Street 1" , "Karachi", "Pakistan");
        Address add2 = new Address("Street2", "Karachi", "Pakistan");
        Address add3 = new Address("Street3", "Karachi", "Pakistan");
        Address add4 = new Address("Street4", "Karachi", "Pakistan");
        Address add5 = new Address("Street5", "Karachi", "Pakistan");
        Address add6 = new Address("Street 6" , "Karachi", "Pakistan");
        Address add7 = new Address("Street7", "Karachi", "Pakistan");
        Address add8 = new Address("Street8", "Karachi", "Pakistan");
        Address add9 = new Address("Street9", "Karachi", "Pakistan");
        Address add10 = new Address("Street10", "Karachi", "Pakistan");

        Student s1 = new Student(
                1,
                1,
                "John",
                "john@gmail.com",
                "0387439721",
                add1,
                LocalDate.of(2000,5,3),
                "Computer Science",
                4,
                2,
                LocalDate.of(2021,8,4),
                StudentStatus.ACTIVE
        );
        Student s2 = new Student(
                2,
                2,
                "Ali",
                "ali@gmail.com",
                "0383943701",
                add2,
                LocalDate.of(2001,4,3),
                "Computer Science",
                3,
                2,
                LocalDate.of(2021,5,4),
                StudentStatus.INACTIVE
        );
        Student s3 = new Student(
                3,
                3,
                "Sam",
                "sam@gmail.com",
                "036937973",
                add3,
                LocalDate.of(2002,3,4),
                "Engineering",
                7,
                4,
                LocalDate.of(2022,7,1),
                StudentStatus.GRADUATED
        );
        Student s4 = new Student(
                4,
                4,
                "Dua",
                "dua@gmail.com",
                "0383678379",
                add4,
                LocalDate.of(2002,8,2),
                "Psychology",
                2,
                1,
                LocalDate.of(2022,7,5),
                StudentStatus.DROPPED
        );

        Student s5 = new Student(
                5,
                5,
                "Laiba",
                "laiba@gmail.com",
                "038639770",
                add5,
                LocalDate.of(2003,6,10),
                "Pharmacy",
                5,
                3,
                LocalDate.of(2021,5,4),
                StudentStatus.ACTIVE
        );
        Student s6 = new Student(
                6,
                6,
                "Smith",
                "smith@gmail.com",
                "035826492",
                add6,
                LocalDate.of(2001,5,4),
                "Computer Science",
                8,
                4,
                LocalDate.of(2021,8,4),
                StudentStatus.GRADUATED
        );
        Student s7 = new Student(
                7,
                7,
                "Maya",
                "maya@gmail.com",
                "0358269472",
                add7,
                LocalDate.of(2002,5,3),
                "Sociology",
                3,
                2,
                LocalDate.of(2022,4,5),
                StudentStatus.ACTIVE
        );
        Student s8 = new Student(
                8,
                8,
                "Mustafa",
                "mustafa@gmail.com",
                "03418693710",
                add8,
                LocalDate.of(2003,2,4),
                "Physics",
                7,
                4,
                LocalDate.of(2023,9,10),
                StudentStatus.ACTIVE
        );
        Student s9 = new Student(
                9,
                9,
                "Fatima",
                "fatima@gmail.com",
                "0387269470",
                add9,
                LocalDate.of(2000,10,21),
                "Mathematics",
                2,
                1,
                LocalDate.of(2022,7,5),
                StudentStatus.DROPPED
        );

        Student s10 = new Student(
                10,
                10,
                "Hasan",
                "hasan@gmail.com",
                "0382649720",
                add10,
                LocalDate.of(2004,7,31),
                "Pharmacy",
                6,
                3,
                LocalDate.of(2024,12,01),
                StudentStatus.INACTIVE
        );
        studentRepository.save(s1);
        studentRepository.save(s2);
        studentRepository.save(s3);
        studentRepository.save(s4);
        studentRepository.save(s5);
        studentRepository.save(s6);
        studentRepository.save(s7);
        studentRepository.save(s8);
        studentRepository.save(s9);
        studentRepository.save(s10);
    }
}
